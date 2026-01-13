package y;

import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface c extends List, b, w3.a {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class a extends j3.b implements c {

        /* renamed from: n, reason: collision with root package name */
        private final c f6110n;

        /* renamed from: o, reason: collision with root package name */
        private final int f6111o;

        /* renamed from: p, reason: collision with root package name */
        private final int f6112p;

        /* renamed from: q, reason: collision with root package name */
        private int f6113q;

        public a(c cVar, int i5, int i6) {
            this.f6110n = cVar;
            this.f6111o = i5;
            this.f6112p = i6;
            c0.d.c(i5, i6, cVar.size());
            this.f6113q = i6 - i5;
        }

        @Override // j3.a
        public int b() {
            return this.f6113q;
        }

        @Override // j3.b, java.util.List
        public Object get(int i5) {
            c0.d.a(i5, this.f6113q);
            return this.f6110n.get(this.f6111o + i5);
        }

        @Override // j3.b, java.util.List
        public c subList(int i5, int i6) {
            c0.d.c(i5, i6, this.f6113q);
            c cVar = this.f6110n;
            int i7 = this.f6111o;
            return new a(cVar, i5 + i7, i7 + i6);
        }
    }

    @Override // java.util.List
    default c subList(int i5, int i6) {
        return new a(this, i5, i6);
    }
}
