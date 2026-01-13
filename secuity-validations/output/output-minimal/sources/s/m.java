package s;

import p0.x0;
import v.h0;
import v.s2;
import y1.h;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    private static final s2 f4557a = h0.j(b.f4562n);

    /* renamed from: b, reason: collision with root package name */
    private static final s2 f4558b = h0.h(null, a.f4561n, 1, null);

    /* renamed from: c, reason: collision with root package name */
    private static final n f4559c;

    /* renamed from: d, reason: collision with root package name */
    private static final n f4560d;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        public static final a f4561n = new a();

        a() {
            super(0);
        }

        @Override // u3.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final l a() {
            return new l(0L, null, 3, null);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        public static final b f4562n = new b();

        b() {
            super(0);
        }

        @Override // u3.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean a() {
            return Boolean.FALSE;
        }
    }

    static {
        h.a aVar = y1.h.f6123n;
        float fA = aVar.a();
        x0.a aVar2 = x0.f4075b;
        f4559c = new n(true, fA, aVar2.e(), (v3.h) null);
        f4560d = new n(false, aVar.a(), aVar2.e(), (v3.h) null);
    }

    public static final l.g a(boolean z4, float f5, long j5) {
        return (y1.h.g(f5, y1.h.f6123n.a()) && x0.l(j5, x0.f4075b.e())) ? z4 ? f4559c : f4560d : new n(z4, f5, j5, (v3.h) null);
    }

    public static final l.e b(boolean z4, float f5, long j5, v.l lVar, int i5, int i6) {
        v.l lVar2;
        l.e eVarA;
        if ((i6 & 1) != 0) {
            z4 = true;
        }
        boolean z5 = z4;
        if ((i6 & 2) != 0) {
            f5 = y1.h.f6123n.a();
        }
        float f6 = f5;
        if ((i6 & 4) != 0) {
            j5 = x0.f4075b.e();
        }
        long j6 = j5;
        if (v.v.L()) {
            v.v.U(-1315814667, i5, -1, "androidx.compose.material3.rippleOrFallbackImplementation (Ripple.kt:230)");
        }
        lVar.M(-1280632857);
        if (((Boolean) lVar.q(f4557a)).booleanValue()) {
            lVar2 = lVar;
            eVarA = r.e.a(z5, f6, j6, lVar2, i5 & 1022, 0);
        } else {
            lVar2 = lVar;
            eVarA = a(z5, f6, j6);
        }
        lVar2.z();
        if (v.v.L()) {
            v.v.T();
        }
        return eVarA;
    }
}
