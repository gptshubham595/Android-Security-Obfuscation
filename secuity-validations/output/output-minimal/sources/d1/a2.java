package d1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a2 {
    public static final long a(int i5, int i6, int i7, int i8) {
        if (!(i5 >= 0 && i5 < 32768)) {
            a1.a.a("Start must be in the range of 0 .. 32767");
        }
        if (!(i6 >= 0 && i6 < 32768)) {
            a1.a.a("Top must be in the range of 0 .. 32767");
        }
        if (!(i7 >= 0 && i7 < 32768)) {
            a1.a.a("End must be in the range of 0 .. 32767");
        }
        if (!(i8 >= 0 && i8 < 32768)) {
            a1.a.a("Bottom must be in the range of 0 .. 32767");
        }
        return z1.d(z1.f1885a.c(i5, i6, i7, i8, true));
    }

    public static /* synthetic */ long b(int i5, int i6, int i7, int i8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i5 = 0;
        }
        if ((i9 & 2) != 0) {
            i6 = 0;
        }
        if ((i9 & 4) != 0) {
            i7 = 0;
        }
        if ((i9 & 8) != 0) {
            i8 = 0;
        }
        return a(i5, i6, i7, i8);
    }
}
