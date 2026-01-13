package i3;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class i {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2810a;

        static {
            int[] iArr = new int[k.values().length];
            try {
                iArr[k.f2811m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[k.f2812n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[k.f2813o.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f2810a = iArr;
        }
    }

    public static g a(k kVar, u3.a aVar) {
        v3.n.e(kVar, "mode");
        v3.n.e(aVar, "initializer");
        int i5 = a.f2810a[kVar.ordinal()];
        int i6 = 2;
        if (i5 == 1) {
            v3.h hVar = null;
            return new s(aVar, hVar, i6, hVar);
        }
        if (i5 == 2) {
            return new r(aVar);
        }
        if (i5 == 3) {
            return new y(aVar);
        }
        throw new l();
    }

    public static g b(u3.a aVar) {
        v3.n.e(aVar, "initializer");
        v3.h hVar = null;
        return new s(aVar, hVar, 2, hVar);
    }
}
