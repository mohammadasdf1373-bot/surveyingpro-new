package androidx.appcompat.widget;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
class t implements Parcelable.Creator {
    t() {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.appcompat.widget.ActionMenuPresenter$SavedState] */
    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ActionMenuPresenter$SavedState createFromParcel(final Parcel parcel) {
        return new Parcelable(parcel) { // from class: androidx.appcompat.widget.ActionMenuPresenter$SavedState
            public static final Parcelable.Creator<ActionMenuPresenter$SavedState> CREATOR = new t();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f1280b;

            {
                this.f1280b = parcel.readInt();
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel2, int i10) {
                parcel2.writeInt(this.f1280b);
            }
        };
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ActionMenuPresenter$SavedState[] newArray(int i10) {
        return new ActionMenuPresenter$SavedState[i10];
    }
}
