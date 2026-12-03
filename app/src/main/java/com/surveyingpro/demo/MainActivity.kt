package com.surveyingpro.demo
import android.app.Activity
import android.os.Bundle
import android.graphics.*
import android.view.*
import android.widget.*
import kotlin.math.*

class MainActivity:Activity(){
 override fun onCreate(savedInstanceState:Bundle?){
  super.onCreate(savedInstanceState)
  window.statusBarColor=Color.rgb(12,19,28);window.navigationBarColor=Color.rgb(12,19,28)
  val root=LinearLayout(this).apply{orientation=1;setBackgroundColor(Color.rgb(10,17,25))}
  root.addView(TextView(this).apply{text="SURVEYING PRO  |  CAD";textSize=18f;setTextColor(-1);gravity=Gravity.CENTER_VERTICAL;setPadding(16,0,0,0);setBackgroundColor(Color.rgb(20,32,45))},LinearLayout.LayoutParams(-1,52))
  val sc=HorizontalScrollView(this);val bar=LinearLayout(this).apply{orientation=0;setBackgroundColor(Color.rgb(20,32,45))}
  val view=CadView(this)
  fun add(label:String,action:()->Unit){bar.addView(Button(this).apply{text=label;textSize=11f;isAllCaps=false;setTextColor(-1);setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(43,62,80)));setOnClickListener{action()}},LinearLayout.LayoutParams(-2,48))}
  sc.addView(bar);root.addView(sc,LinearLayout.LayoutParams(-1,52));root.addView(view,LinearLayout.LayoutParams(-1,0,1f))
  val info=TextView(this).apply{text="آماده";textSize=12f;setTextColor(Color.LTGRAY);setPadding(10,8,10,8);setBackgroundColor(Color.rgb(20,32,45))}
  root.addView(info,LinearLayout.LayoutParams(-1,36));view.status={info.text=it}
  add("انتخاب"){view.mode=CadView.Mode.SELECT};add("دست"){view.mode=CadView.Mode.PAN}
  add("نقطه"){view.mode=CadView.Mode.POINT};add("خط"){view.mode=CadView.Mode.LINE}
  add("پلی‌لاین"){view.mode=CadView.Mode.POLY};add("پایان"){view.finish()}
  add("دایره"){view.mode=CadView.Mode.CIRCLE};add("مستطیل"){view.mode=CadView.Mode.RECT}
  add("رنگ"){view.colorNext()};add("حذف"){view.delete()};add("برگشت"){view.undo()};add("نقشه جدید"){view.clear()}
  setContentView(root)
 }
}
private data class Shape(val type:Int,val pts:MutableList<PointF>,var color:Int)
private class CadView(c:android.content.Context):View(c){
 enum class Mode{SELECT,PAN,POINT,LINE,POLY,CIRCLE,RECT}
 enum class Dummy{X}
 var mode=Mode.SELECT
 var status:((String)->Unit)?=null
 private val items=mutableListOf<Shape>();private val undoStack=ArrayDeque<List<Shape>>()
 private var chosen=-1;private var draft:MutableList<PointF>?=null
 private var zoom=1f;private var tx=0f;private var ty=0f;private var down=PointF();private var last=PointF()
 private val palette=intArrayOf(Color.CYAN,Color.GREEN,Color.YELLOW,Color.MAGENTA,Color.WHITE);private var ci=0
 private val pen=Paint(3).apply{isAntiAlias=true;style=Paint.Style.STROKE;strokeWidth=2f}
 private val pinch=ScaleGestureDetector(c,object:ScaleGestureDetector.SimpleOnScaleGestureListener(){override fun onScale(d:ScaleGestureDetector):Boolean{val old=zoom;zoom=(zoom*d.scaleFactor).coerceIn(.2f,15f);val f=zoom/old;tx=d.focusX-(d.focusX-tx)*f;ty=d.focusY-(d.focusY-ty)*f;invalidate();return true}})
 init{setBackgroundColor(Color.rgb(10,17,25))}
 private fun w(x:Float,y:Float)=PointF((x-tx)/zoom,(y-ty)/zoom)
 private fun s(a:PointF)=PointF(a.x*zoom+tx,a.y*zoom+ty)
 private fun save(){undoStack.addLast(items.map{Shape(it.type,it.pts.map{p->PointF(p.x,p.y)}.toMutableList(),it.color)});if(undoStack.size>25)undoStack.removeFirst()}
 fun undo(){if(undoStack.isNotEmpty()){items.clear();items.addAll(undoStack.removeLast());chosen=-1;invalidate();report()}}
 fun clear(){save();items.clear();draft=null;chosen=-1;zoom=1f;tx=width/2f;ty=height/2f;invalidate();report()}
 fun colorNext(){if(chosen in items.indices){save();ci=(ci+1)%palette.size;items[chosen].color=palette[ci];invalidate()}}
 fun delete(){if(chosen in items.indices){save();items.removeAt(chosen);chosen=-1;invalidate();report()}}
 fun finish(){if(draft!=null&&draft!!.size>1){save();items.add(Shape(4,draft!!.toMutableList(),palette[ci]))};draft=null;invalidate();report()}
 private fun bounds(a:List<PointF>)=RectF(a.minOf{it.x},a.minOf{it.y},a.maxOf{it.x},a.maxOf{it.y})
 private fun hit(a:PointF):Int{for(i in items.indices.reversed()){val b=bounds(items[i].pts);if(a.x>=b.left-12/zoom&&a.x<=b.right+12/zoom&&a.y>=b.top-12/zoom&&a.y<=b.bottom+12/zoom)return i};return -1}
 override fun onDraw(c:Canvas){
  super.onDraw(c);pen.color=Color.rgb(27,43,57);pen.strokeWidth=1f
  val step=48*zoom;if(step>10){var x=((tx%step)+step)%step;while(x<width){c.drawLine(x,0f,x,height.toFloat(),pen);x+=step};var y=((ty%step)+step)%step;while(y<height){c.drawLine(0f,y,width.toFloat(),y,pen);y+=step}}
  items.forEachIndexed{i,a->drawShape(c,a,i==chosen)}
  draft?.let{a->if(a.isNotEmpty()){pen.color=palette[ci];val p=Path();val f=s(a[0]);p.moveTo(f.x,f.y);a.drop(1).forEach{val q=s(it);p.lineTo(q.x,q.y)};c.drawPath(p,pen)}}
 }
 private fun drawShape(c:Canvas,a:Shape,sel:Boolean){
  pen.color=if(sel)Color.WHITE else a.color;pen.strokeWidth=if(sel)3f else 2f
  val q=a.pts.map{ s(it) }
  when(a.type){0->{val z=q[0];c.drawCircle(z.x,z.y,5f,pen);c.drawLine(z.x-9,z.y,z.x+9,z.y,pen);c.drawLine(z.x,z.y-9,z.x,z.y+9,pen)}
   1->if(q.size>1)c.drawLine(q[0].x,q[0].y,q[1].x,q[1].y,pen)
   2->if(q.size>1)c.drawCircle(q[0].x,q[0].y,hypot((q[1].x-q[0].x).toDouble(),(q[1].y-q[0].y).toDouble()).toFloat(),pen)
   3->if(q.size>1)c.drawRect(q[0].x,q[0].y,q[1].x,q[1].y,pen)
   4->if(q.size>1){val p=Path();p.moveTo(q[0].x,q[0].y);q.drop(1).forEach{p.lineTo(it.x,it.y)};c.drawPath(p,pen)}
  }
  if(sel){pen.color=Color.WHITE;pen.pathEffect=DashPathEffect(floatArrayOf(7f,5f),0f);val b=bounds(a.pts);val f=s(PointF(b.left,b.top));val z=s(PointF(b.right,b.bottom));c.drawRect(f.x-6,f.y-6,z.x+6,z.y+6,pen);pen.pathEffect=null}
 }
 override fun onTouchEvent(e:MotionEvent):Boolean{
  pinch.onTouchEvent(e);if(e.pointerCount>1)return true
  val p=w(e.x,e.y)
  when(e.action){
   MotionEvent.ACTION_DOWN->{down=PointF(e.x,e.y);last=PointF(e.x,e.y);if(mode==Mode.SELECT)chosen=hit(p);invalidate();return true}
   MotionEvent.ACTION_MOVE->{val dx=e.x-last.x;val dy=e.y-last.y
    if(mode==Mode.PAN||(mode==Mode.SELECT&&chosen<0)){tx+=dx;ty+=dy}
    else if(mode==Mode.SELECT&&chosen in items.indices)items[chosen].pts.forEach{it.x+=dx/zoom;it.y+=dy/zoom}
    last=PointF(e.x,e.y);invalidate();return true}
   MotionEvent.ACTION_UP->{val moved=hypot((e.x-down.x).toDouble(),(e.y-down.y).toDouble())>8
    if(!moved)when(mode){
     Mode.POINT->{save();items.add(Shape(0, mutableListOf(p),palette[ci]))}
     Mode.LINE,Mode.CIRCLE,Mode.RECT->{if(draft==null)draft= mutableListOf(p) else{save();val t=when(mode){Mode.LINE->1;Mode.CIRCLE->2;else->3};items.add(Shape(t, mutableListOf(draft!![0],p),palette[ci]));draft=null}}
     Mode.POLY->{if(draft==null)draft= mutableListOf(p) else draft!!.add(p)}
     else->Unit
    }
    invalidate();report();return true}
  };return true
 }
 private fun report(){status?.invoke("عوارض: "+items.size+"   |   "+mode.name+"   |   "+(zoom*100).toInt()+"%")}
}
