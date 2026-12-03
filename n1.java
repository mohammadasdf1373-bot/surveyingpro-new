package androidx.core.app;

import android.app.Notification;
import android.app.Person;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class n1 {
    static Notification.Builder a(Notification.Builder builder, Person person) {
        return builder.addPerson(person);
    }

    static Notification.Action.Builder b(Notification.Action.Builder builder, int i10) {
        return builder.setSemanticAction(i10);
    }
}
