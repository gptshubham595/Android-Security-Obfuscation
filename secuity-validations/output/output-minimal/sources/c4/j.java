package c4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface j extends x1 {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements j {

        /* renamed from: a, reason: collision with root package name */
        private final u3.l f1443a;

        public a(u3.l lVar) {
            this.f1443a = lVar;
        }

        @Override // c4.j
        public void a(Throwable th) {
            this.f1443a.i(th);
        }

        public String toString() {
            return "CancelHandler.UserSupplied[" + k0.a(this.f1443a) + '@' + k0.b(this) + ']';
        }
    }

    void a(Throwable th);
}
