package a5;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import com.glodon.drawingexplorer.R;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public class e extends ProgressDialog {
    public e(Context context, int i10) {
        super(context, i10);
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.customprogressdialog);
    }
}
