package androidx.compose.ui.layout;

import androidx.compose.ui.layout.l;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class c extends r {

    /* renamed from: b, reason: collision with root package name */
    public static final a f323b = new a(null);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: androidx.compose.ui.layout.c$a$a, reason: collision with other inner class name */
        static final class C0005a extends v3.o implements u3.p {

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ c[] f324n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0005a(c[] cVarArr) {
                super(2);
                this.f324n = cVarArr;
            }

            public final Float c(l.a aVar, float f5) {
                return Float.valueOf(s.b(aVar, true, this.f324n, f5));
            }

            @Override // u3.p
            public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
                return c((l.a) obj, ((Number) obj2).floatValue());
            }
        }

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        static final class b extends v3.o implements u3.p {

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ c[] f325n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(c[] cVarArr) {
                super(2);
                this.f325n = cVarArr;
            }

            public final Float c(l.a aVar, float f5) {
                return Float.valueOf(s.b(aVar, false, this.f325n, f5));
            }

            @Override // u3.p
            public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
                return c((l.a) obj, ((Number) obj2).floatValue());
            }
        }

        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final c a(c... cVarArr) {
            return new c(new C0005a(cVarArr), null);
        }

        public final c b(c... cVarArr) {
            return new c(new b(cVarArr), null);
        }

        private a() {
        }
    }

    public /* synthetic */ c(u3.p pVar, v3.h hVar) {
        this(pVar);
    }

    @Override // androidx.compose.ui.layout.r
    public float a(float f5, b1.i iVar, b1.i iVar2) {
        return Float.intBitsToFloat((int) (iVar2.k0(iVar, o0.f.e((Float.floatToRawIntBits(((int) (iVar.d0() >> 32)) / 2.0f) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L))) & 4294967295L));
    }

    private c(u3.p pVar) {
        super(pVar, null);
    }

    public c() {
        this(null);
    }
}
