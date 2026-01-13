package p0;

import android.graphics.Path;
import p0.m1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class m0 {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4036a;

        static {
            int[] iArr = new int[m1.b.values().length];
            try {
                iArr[m1.b.f4039m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m1.b.f4040n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f4036a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final m1 a() {
        return new l0(null, 1, 0 == true ? 1 : 0);
    }

    public static final void c(String str) {
        throw new IllegalStateException(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Path.Direction d(m1.b bVar) {
        int i5 = a.f4036a[bVar.ordinal()];
        if (i5 == 1) {
            return Path.Direction.CCW;
        }
        if (i5 == 2) {
            return Path.Direction.CW;
        }
        throw new i3.l();
    }
}
