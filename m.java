package androidx.profileinstaller;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
class m implements n {
    m() {
    }

    @Override // androidx.profileinstaller.n
    public void a(int i10, Object obj) {
        String str;
        switch (i10) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i10 == 6 || i10 == 7 || i10 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // androidx.profileinstaller.n
    public void b(int i10, Object obj) {
        String str;
        if (i10 == 1) {
            str = "DIAGNOSTIC_CURRENT_PROFILE_EXISTS";
        } else if (i10 == 2) {
            str = "DIAGNOSTIC_CURRENT_PROFILE_DOES_NOT_EXIST";
        } else if (i10 == 3) {
            str = "DIAGNOSTIC_REF_PROFILE_EXISTS";
        } else if (i10 != 4) {
            str = i10 != 5 ? "" : "DIAGNOSTIC_PROFILE_IS_COMPRESSED";
        } else {
            str = "DIAGNOSTIC_REF_PROFILE_DOES_NOT_EXIST";
        }
        Log.d("ProfileInstaller", str);
    }
}
