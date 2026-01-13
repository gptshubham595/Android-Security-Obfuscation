package a2;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Typeface;
import android.util.Log;
import androidx.lifecycle.q0;
import androidx.lifecycle.s0;
import h3.h;
import i.f0;
import i.m0;
import java.util.WeakHashMap;
import m.n;
import m.r;
import m.t;
import o1.l;
import o1.p;
import p3.g;
import u2.e;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class b implements s0, h, p, e {

    /* renamed from: e, reason: collision with root package name */
    public static b f39e;

    /* renamed from: f, reason: collision with root package name */
    public static b f40f;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f41d;

    public /* synthetic */ b(int i4) {
        this.f41d = i4;
    }

    public static final m.a b(String str, int i4) {
        WeakHashMap weakHashMap = t.f2107u;
        return new m.a(str, i4);
    }

    public static final r c(String str, int i4) {
        WeakHashMap weakHashMap = t.f2107u;
        return new r(new n(0, 0, 0, 0), str);
    }

    public static Typeface f(String str, l lVar, int i4) {
        if (i4 == 0 && g.a(lVar, l.f2432f) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), lVar.f2434d, i4 == 1);
    }

    public static Typeface g(String str, l lVar, int i4) {
        if (i4 == 0 && g.a(lVar, l.f2432f) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int iL = o1.b.l(lVar, i4);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(iL) : Typeface.create(str, iL);
    }

    @Override // androidx.lifecycle.s0
    public q0 a(Class cls) {
        return o1.b.h(cls);
    }

    @Override // u2.e
    public void d() {
        switch (this.f41d) {
            case 26:
                break;
            default:
                Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
                break;
        }
    }

    @Override // u2.e
    public void e(int i4, Object obj) {
        String str;
        switch (this.f41d) {
            case 26:
                break;
            default:
                switch (i4) {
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
                if (i4 != 6 && i4 != 7 && i4 != 8) {
                    Log.d("ProfileInstaller", str);
                    break;
                } else {
                    Log.e("ProfileInstaller", str, (Throwable) obj);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.Typeface h(o1.n r5, o1.l r6, int r7) {
        /*
            r4 = this;
            int r0 = r4.f41d
            switch(r0) {
                case 22: goto L66;
                default: goto L5;
            }
        L5:
            r5.getClass()
            int r5 = r6.f2434d
            int r5 = r5 / 100
            java.lang.String r0 = "sans-serif"
            r1 = 2
            if (r5 < 0) goto L16
            if (r5 >= r1) goto L16
            java.lang.String r5 = "sans-serif-thin"
            goto L38
        L16:
            r2 = 4
            if (r1 > r5) goto L1e
            if (r5 >= r2) goto L1e
            java.lang.String r5 = "sans-serif-light"
            goto L38
        L1e:
            if (r5 != r2) goto L22
        L20:
            r5 = r0
            goto L38
        L22:
            r1 = 5
            if (r5 != r1) goto L28
            java.lang.String r5 = "sans-serif-medium"
            goto L38
        L28:
            r1 = 6
            r2 = 8
            if (r1 > r5) goto L30
            if (r5 >= r2) goto L30
            goto L20
        L30:
            if (r2 > r5) goto L20
            r1 = 11
            if (r5 >= r1) goto L20
            java.lang.String r5 = "sans-serif-black"
        L38:
            int r1 = r5.length()
            r2 = 0
            if (r1 != 0) goto L40
            goto L5f
        L40:
            android.graphics.Typeface r5 = g(r5, r6, r7)
            android.graphics.Typeface r1 = android.graphics.Typeface.DEFAULT
            int r3 = o1.b.l(r6, r7)
            android.graphics.Typeface r1 = android.graphics.Typeface.create(r1, r3)
            boolean r1 = p3.g.a(r5, r1)
            if (r1 != 0) goto L5f
            android.graphics.Typeface r1 = g(r2, r6, r7)
            boolean r1 = p3.g.a(r5, r1)
            if (r1 != 0) goto L5f
            r2 = r5
        L5f:
            if (r2 != 0) goto L65
            android.graphics.Typeface r2 = g(r0, r6, r7)
        L65:
            return r2
        L66:
            r5.getClass()
            java.lang.String r5 = "sans-serif"
            android.graphics.Typeface r5 = f(r5, r6, r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.b.h(o1.n, o1.l, int):android.graphics.Typeface");
    }

    public Signature[] i(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public boolean j(CharSequence charSequence) {
        return false;
    }

    public String toString() {
        switch (this.f41d) {
            case 10:
                return "CompositionErrorContext";
            default:
                return super.toString();
        }
    }

    public b() {
        this.f41d = 20;
        new i.r(16);
        long[] jArr = m0.f1552a;
        new f0();
    }

    private final void k() {
    }

    private final void l(int i4, Object obj) {
    }
}
