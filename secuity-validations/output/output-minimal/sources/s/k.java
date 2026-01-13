package s;

import p0.x0;
import v.h0;
import v.s2;
import v.x2;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    private static final s2 f4545a = h0.j(a.f4546n);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        public static final a f4546n = new a();

        a() {
            super(0);
        }

        @Override // u3.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean a() {
            return Boolean.FALSE;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.p {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ x f4547n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ u3.p f4548o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(x xVar, u3.p pVar) {
            super(2);
            this.f4547n = xVar;
            this.f4548o = pVar;
        }

        public final void c(v.l lVar, int i5) {
            if ((i5 & 3) == 2 && lVar.C()) {
                lVar.f();
                return;
            }
            if (v.v.L()) {
                v.v.U(-1066563262, i5, -1, "androidx.compose.material3.MaterialTheme.<anonymous> (MaterialTheme.kt:68)");
            }
            v.a(this.f4547n.a(), this.f4548o, lVar, 0);
            if (v.v.L()) {
                v.v.T();
            }
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((v.l) obj, ((Number) obj2).intValue());
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c extends v3.o implements u3.p {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ s.b f4549n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ s f4550o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ x f4551p;

        /* renamed from: q, reason: collision with root package name */
        final /* synthetic */ u3.p f4552q;

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f4553r;

        /* renamed from: s, reason: collision with root package name */
        final /* synthetic */ int f4554s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(s.b bVar, s sVar, x xVar, u3.p pVar, int i5, int i6) {
            super(2);
            this.f4549n = bVar;
            this.f4550o = sVar;
            this.f4551p = xVar;
            this.f4552q = pVar;
            this.f4553r = i5;
            this.f4554s = i6;
        }

        public final void c(v.l lVar, int i5) {
            k.a(this.f4549n, this.f4550o, this.f4551p, this.f4552q, lVar, x2.a(this.f4553r | 1), this.f4554s);
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((v.l) obj, ((Number) obj2).intValue());
            return i3.x.f2830a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(s.b r18, s.s r19, s.x r20, u3.p r21, v.l r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.k.a(s.b, s.s, s.x, u3.p, v.l, int, int):void");
    }

    public static final q.c b(s.b bVar, v.l lVar, int i5) {
        if (v.v.L()) {
            v.v.U(1866455512, i5, -1, "androidx.compose.material3.rememberTextSelectionColors (MaterialTheme.kt:159)");
        }
        long jQ = bVar.q();
        boolean zM = lVar.m(jQ);
        Object objJ = lVar.j();
        if (zM || objJ == v.l.f5366a.a()) {
            q.c cVar = new q.c(jQ, x0.j(jQ, 0.4f, 0.0f, 0.0f, 0.0f, 14, null), null);
            lVar.A(cVar);
            objJ = cVar;
        }
        q.c cVar2 = (q.c) objJ;
        if (v.v.L()) {
            v.v.T();
        }
        return cVar2;
    }
}
