package q1;

import v.t4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface h0 extends t4 {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements h0 {

        /* renamed from: m, reason: collision with root package name */
        private final Object f4285m;

        /* renamed from: n, reason: collision with root package name */
        private final boolean f4286n;

        public a(Object obj, boolean z4) {
            this.f4285m = obj;
            this.f4286n = z4;
        }

        @Override // q1.h0
        public boolean e() {
            return this.f4286n;
        }

        @Override // v.t4
        public Object getValue() {
            return this.f4285m;
        }

        public /* synthetic */ a(Object obj, boolean z4, int i5, v3.h hVar) {
            this(obj, (i5 & 2) != 0 ? true : z4);
        }
    }

    boolean e();
}
