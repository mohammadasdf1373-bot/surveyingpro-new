package com.bykv.vk.openvk.preload.a.b;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public final class g<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Comparator<Comparable> f6656d = new Comparator<Comparable>() { // from class: com.bykv.vk.openvk.preload.a.b.g.1
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static /* synthetic */ boolean f6657i = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f6658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f6659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final d<K, V> f6660c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Comparator<? super K> f6661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d<K, V> f6662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f6663g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b f6664h;

    /* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
    final class a extends AbstractSet<Map.Entry<Object, Object>> {
        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            g.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && g.this.a((Map.Entry<?, ?>) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<Object, Object>> iterator() {
            return new c(this) { // from class: com.bykv.vk.openvk.preload.a.b.g.a.1
                {
                    g gVar = g.this;
                }

                @Override // java.util.Iterator
                public final /* synthetic */ Object next() {
                    return a();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            d<K, V> dVarA;
            if (!(obj instanceof Map.Entry) || (dVarA = g.this.a((Map.Entry<?, ?>) obj)) == null) {
                return false;
            }
            g.this.a((d) dVarA, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return g.this.f6658a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
    final class b extends AbstractSet<Object> {
        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            g.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return g.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Object> iterator() {
            return new c(this) { // from class: com.bykv.vk.openvk.preload.a.b.g.b.1
                {
                    g gVar = g.this;
                }

                @Override // java.util.Iterator
                public final Object next() {
                    return a().f6676f;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            return g.this.a(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return g.this.f6658a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
    abstract class c<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d<Object, Object> f6667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d<Object, Object> f6668b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f6669c;

        c() {
            this.f6667a = g.this.f6660c.f6674d;
            this.f6669c = g.this.f6659b;
        }

        final d<Object, Object> a() {
            d<Object, Object> dVar = this.f6667a;
            g gVar = g.this;
            if (dVar == gVar.f6660c) {
                throw new NoSuchElementException();
            }
            if (gVar.f6659b != this.f6669c) {
                throw new ConcurrentModificationException();
            }
            this.f6667a = dVar.f6674d;
            this.f6668b = dVar;
            return dVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f6667a != g.this.f6660c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Iterator
        public final void remove() {
            d<Object, Object> dVar = this.f6668b;
            if (dVar == null) {
                throw new IllegalStateException();
            }
            g.this.a((d) dVar, true);
            this.f6668b = null;
            this.f6669c = g.this.f6659b;
        }
    }

    public g() {
        this(f6656d);
    }

    private d<K, V> a(K k10, boolean z10) {
        int iCompareTo;
        d<K, V> dVar;
        Comparator<? super K> comparator = this.f6661e;
        d<K, V> dVar2 = this.f6662f;
        if (dVar2 != null) {
            Comparable comparable = comparator == f6656d ? (Comparable) k10 : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(dVar2.f6676f) : comparator.compare(k10, dVar2.f6676f);
                if (iCompareTo != 0) {
                    d<K, V> dVar3 = iCompareTo < 0 ? dVar2.f6672b : dVar2.f6673c;
                    if (dVar3 == null) {
                        break;
                    }
                    dVar2 = dVar3;
                } else {
                    return dVar2;
                }
            }
        } else {
            iCompareTo = 0;
        }
        if (!z10) {
            return null;
        }
        d<K, V> dVar4 = this.f6660c;
        if (dVar2 != null) {
            dVar = new d<>(dVar2, k10, dVar4, dVar4.f6675e);
            if (iCompareTo < 0) {
                dVar2.f6672b = dVar;
            } else {
                dVar2.f6673c = dVar;
            }
            b(dVar2, true);
        } else {
            if (comparator == f6656d && !(k10 instanceof Comparable)) {
                throw new ClassCastException(k10.getClass().getName() + " is not Comparable");
            }
            dVar = new d<>(dVar2, k10, dVar4, dVar4.f6675e);
            this.f6662f = dVar;
        }
        this.f6658a++;
        this.f6659b++;
        return dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private d<K, V> b(Object obj) {
        if (obj != 0) {
            try {
                return a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f6662f = null;
        this.f6658a = 0;
        this.f6659b++;
        d<K, V> dVar = this.f6660c;
        dVar.f6675e = dVar;
        dVar.f6674d = dVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return b(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        a aVar = this.f6663g;
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a();
        this.f6663g = aVar2;
        return aVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        d<K, V> dVarB = b(obj);
        if (dVarB != null) {
            return dVarB.f6677g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        b bVar = this.f6664h;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        this.f6664h = bVar2;
        return bVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k10, V v10) {
        if (k10 == null) {
            throw new NullPointerException("key == null");
        }
        d<K, V> dVarA = a((Object) k10, true);
        V v11 = dVarA.f6677g;
        dVarA.f6677g = v10;
        return v11;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        d<K, V> dVarA = a(obj);
        if (dVarA != null) {
            return dVarA.f6677g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f6658a;
    }

    private g(Comparator<? super K> comparator) {
        this.f6658a = 0;
        this.f6659b = 0;
        this.f6660c = new d<>();
        this.f6661e = comparator == null ? f6656d : comparator;
    }

    private void b(d<K, V> dVar, boolean z10) {
        while (dVar != null) {
            d<K, V> dVar2 = dVar.f6672b;
            d<K, V> dVar3 = dVar.f6673c;
            int i10 = dVar2 != null ? dVar2.f6678h : 0;
            int i11 = dVar3 != null ? dVar3.f6678h : 0;
            int i12 = i10 - i11;
            if (i12 == -2) {
                d<K, V> dVar4 = dVar3.f6672b;
                d<K, V> dVar5 = dVar3.f6673c;
                int i13 = (dVar4 != null ? dVar4.f6678h : 0) - (dVar5 != null ? dVar5.f6678h : 0);
                if (i13 == -1 || (i13 == 0 && !z10)) {
                    a((d) dVar);
                } else {
                    if (!f6657i && i13 != 1) {
                        throw new AssertionError();
                    }
                    b((d) dVar3);
                    a((d) dVar);
                }
                if (z10) {
                    return;
                }
            } else if (i12 == 2) {
                d<K, V> dVar6 = dVar2.f6672b;
                d<K, V> dVar7 = dVar2.f6673c;
                int i14 = (dVar6 != null ? dVar6.f6678h : 0) - (dVar7 != null ? dVar7.f6678h : 0);
                if (i14 == 1 || (i14 == 0 && !z10)) {
                    b((d) dVar);
                } else {
                    if (!f6657i && i14 != -1) {
                        throw new AssertionError();
                    }
                    a((d) dVar2);
                    b((d) dVar);
                }
                if (z10) {
                    return;
                }
            } else if (i12 == 0) {
                dVar.f6678h = i10 + 1;
                if (z10) {
                    return;
                }
            } else {
                if (!f6657i && i12 != -1 && i12 != 1) {
                    throw new AssertionError();
                }
                dVar.f6678h = Math.max(i10, i11) + 1;
                if (!z10) {
                    return;
                }
            }
            dVar = dVar.f6671a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
    final class d<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        d<K, V> f6671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        d<K, V> f6672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        d<K, V> f6673c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        d<K, V> f6674d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        d<K, V> f6675e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final K f6676f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        V f6677g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f6678h;

        d() {
            this.f6676f = null;
            this.f6675e = this;
            this.f6674d = this;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k10 = this.f6676f;
                if (k10 != null ? k10.equals(entry.getKey()) : entry.getKey() == null) {
                    V v10 = this.f6677g;
                    if (v10 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (v10.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f6676f;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f6677g;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k10 = this.f6676f;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v10 = this.f6677g;
            return iHashCode ^ (v10 != null ? v10.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v10) {
            V v11 = this.f6677g;
            this.f6677g = v10;
            return v11;
        }

        public final String toString() {
            return this.f6676f + "=" + this.f6677g;
        }

        d(d<K, V> dVar, K k10, d<K, V> dVar2, d<K, V> dVar3) {
            this.f6671a = dVar;
            this.f6676f = k10;
            this.f6678h = 1;
            this.f6674d = dVar2;
            this.f6675e = dVar3;
            dVar3.f6674d = this;
            dVar2.f6675e = this;
        }
    }

    final d<K, V> a(Map.Entry<?, ?> entry) {
        d<K, V> dVarB = b(entry.getKey());
        if (dVarB == null) {
            return null;
        }
        V v10 = dVarB.f6677g;
        Object value = entry.getValue();
        if (v10 == value || (v10 != null && v10.equals(value))) {
            return dVarB;
        }
        return null;
    }

    final void a(d<K, V> dVar, boolean z10) {
        int i10;
        if (z10) {
            d<K, V> dVar2 = dVar.f6675e;
            dVar2.f6674d = dVar.f6674d;
            dVar.f6674d.f6675e = dVar2;
        }
        d<K, V> dVar3 = dVar.f6672b;
        d<K, V> dVar4 = dVar.f6673c;
        d<K, V> dVar5 = dVar.f6671a;
        int i11 = 0;
        if (dVar3 != null && dVar4 != null) {
            if (dVar3.f6678h > dVar4.f6678h) {
                d<K, V> dVar6 = dVar3.f6673c;
                while (true) {
                    d<K, V> dVar7 = dVar6;
                    dVar4 = dVar3;
                    dVar3 = dVar7;
                    if (dVar3 == null) {
                        break;
                    } else {
                        dVar6 = dVar3.f6673c;
                    }
                }
            } else {
                while (true) {
                    d<K, V> dVar8 = dVar4.f6672b;
                    if (dVar8 == null) {
                        break;
                    } else {
                        dVar4 = dVar8;
                    }
                }
            }
            a((d) dVar4, false);
            d<K, V> dVar9 = dVar.f6672b;
            if (dVar9 != null) {
                i10 = dVar9.f6678h;
                dVar4.f6672b = dVar9;
                dVar9.f6671a = dVar4;
                dVar.f6672b = null;
            } else {
                i10 = 0;
            }
            d<K, V> dVar10 = dVar.f6673c;
            if (dVar10 != null) {
                i11 = dVar10.f6678h;
                dVar4.f6673c = dVar10;
                dVar10.f6671a = dVar4;
                dVar.f6673c = null;
            }
            dVar4.f6678h = Math.max(i10, i11) + 1;
            a(dVar, dVar4);
            return;
        }
        if (dVar3 != null) {
            a(dVar, dVar3);
            dVar.f6672b = null;
        } else if (dVar4 != null) {
            a(dVar, dVar4);
            dVar.f6673c = null;
        } else {
            a(dVar, (d) null);
        }
        b(dVar5, false);
        this.f6658a--;
        this.f6659b++;
    }

    private void b(d<K, V> dVar) {
        d<K, V> dVar2 = dVar.f6672b;
        d<K, V> dVar3 = dVar.f6673c;
        d<K, V> dVar4 = dVar2.f6672b;
        d<K, V> dVar5 = dVar2.f6673c;
        dVar.f6672b = dVar5;
        if (dVar5 != null) {
            dVar5.f6671a = dVar;
        }
        a(dVar, dVar2);
        dVar2.f6673c = dVar;
        dVar.f6671a = dVar2;
        int iMax = Math.max(dVar3 != null ? dVar3.f6678h : 0, dVar5 != null ? dVar5.f6678h : 0) + 1;
        dVar.f6678h = iMax;
        dVar2.f6678h = Math.max(iMax, dVar4 != null ? dVar4.f6678h : 0) + 1;
    }

    final d<K, V> a(Object obj) {
        d<K, V> dVarB = b(obj);
        if (dVarB != null) {
            a((d) dVarB, true);
        }
        return dVarB;
    }

    private void a(d<K, V> dVar, d<K, V> dVar2) {
        d<K, V> dVar3 = dVar.f6671a;
        dVar.f6671a = null;
        if (dVar2 != null) {
            dVar2.f6671a = dVar3;
        }
        if (dVar3 != null) {
            if (dVar3.f6672b == dVar) {
                dVar3.f6672b = dVar2;
                return;
            } else {
                if (!f6657i && dVar3.f6673c != dVar) {
                    throw new AssertionError();
                }
                dVar3.f6673c = dVar2;
                return;
            }
        }
        this.f6662f = dVar2;
    }

    private void a(d<K, V> dVar) {
        d<K, V> dVar2 = dVar.f6672b;
        d<K, V> dVar3 = dVar.f6673c;
        d<K, V> dVar4 = dVar3.f6672b;
        d<K, V> dVar5 = dVar3.f6673c;
        dVar.f6673c = dVar4;
        if (dVar4 != null) {
            dVar4.f6671a = dVar;
        }
        a(dVar, dVar3);
        dVar3.f6672b = dVar;
        dVar.f6671a = dVar3;
        int iMax = Math.max(dVar2 != null ? dVar2.f6678h : 0, dVar4 != null ? dVar4.f6678h : 0) + 1;
        dVar.f6678h = iMax;
        dVar3.f6678h = Math.max(iMax, dVar5 != null ? dVar5.f6678h : 0) + 1;
    }
}
