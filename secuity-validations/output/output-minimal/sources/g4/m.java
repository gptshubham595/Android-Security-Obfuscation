package g4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface m extends f4.c {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public static /* synthetic */ f4.c a(m mVar, m3.g gVar, int i5, e4.a aVar, int i6, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fuse");
            }
            if ((i6 & 1) != 0) {
                gVar = m3.h.f3540m;
            }
            if ((i6 & 2) != 0) {
                i5 = -3;
            }
            if ((i6 & 4) != 0) {
                aVar = e4.a.f1940m;
            }
            return mVar.b(gVar, i5, aVar);
        }
    }

    f4.c b(m3.g gVar, int i5, e4.a aVar);
}
