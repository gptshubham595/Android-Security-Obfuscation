package androidx.compose.ui.layout;

import androidx.compose.ui.layout.l;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class x extends r {

    /* renamed from: b, reason: collision with root package name */
    public static final a f441b = new a(null);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: androidx.compose.ui.layout.x$a$a, reason: collision with other inner class name */
        static final class C0007a extends v3.o implements u3.p {

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ x[] f442n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0007a(x[] xVarArr) {
                super(2);
                this.f442n = xVarArr;
            }

            public final Float c(l.a aVar, float f5) {
                return Float.valueOf(s.b(aVar, true, this.f442n, f5));
            }

            @Override // u3.p
            public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
                return c((l.a) obj, ((Number) obj2).floatValue());
            }
        }

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        static final class b extends v3.o implements u3.p {

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ x[] f443n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(x[] xVarArr) {
                super(2);
                this.f443n = xVarArr;
            }

            public final Float c(l.a aVar, float f5) {
                return Float.valueOf(s.b(aVar, false, this.f443n, f5));
            }

            @Override // u3.p
            public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
                return c((l.a) obj, ((Number) obj2).floatValue());
            }
        }

        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final x a(u3.p pVar) {
            return new x(pVar, null);
        }

        public final x b(x... xVarArr) {
            return a(new C0007a(xVarArr));
        }

        public final x c(x... xVarArr) {
            return a(new b(xVarArr));
        }

        private a() {
        }
    }

    public /* synthetic */ x(u3.p pVar, v3.h hVar) {
        this(pVar);
    }

    @Override // androidx.compose.ui.layout.r
    public float a(float f5, b1.i iVar, b1.i iVar2) {
        float fD0 = ((int) (iVar.d0() & 4294967295L)) / 2.0f;
        return Float.intBitsToFloat((int) (iVar2.k0(iVar, o0.f.e((Float.floatToRawIntBits(fD0) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32))) >> 32));
    }

    private x(u3.p pVar) {
        super(pVar, null);
    }

    public x() {
        this(null);
    }
}
