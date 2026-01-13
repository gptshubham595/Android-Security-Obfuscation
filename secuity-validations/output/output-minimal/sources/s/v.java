package s;

import n1.o2;
import v.h0;
import v.k4;
import v.r3;
import v.s2;
import v.t2;
import v.x2;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class v {

    /* renamed from: a, reason: collision with root package name */
    private static final s2 f4654a = h0.g(k4.i(), a.f4655n);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        public static final a f4655n = new a();

        a() {
            super(0);
        }

        @Override // u3.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final o2 a() {
            return u.h.a();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.p {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ o2 f4656n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ u3.p f4657o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ int f4658p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(o2 o2Var, u3.p pVar, int i5) {
            super(2);
            this.f4656n = o2Var;
            this.f4657o = pVar;
            this.f4658p = i5;
        }

        public final void c(v.l lVar, int i5) {
            v.a(this.f4656n, this.f4657o, lVar, x2.a(this.f4658p | 1));
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((v.l) obj, ((Number) obj2).intValue());
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c extends v3.o implements u3.p {
        final /* synthetic */ int A;
        final /* synthetic */ int B;
        final /* synthetic */ u3.l C;
        final /* synthetic */ o2 D;
        final /* synthetic */ int E;
        final /* synthetic */ int F;
        final /* synthetic */ int G;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ String f4659n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ i0.k f4660o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ long f4661p;

        /* renamed from: q, reason: collision with root package name */
        final /* synthetic */ long f4662q;

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ q1.p f4663r;

        /* renamed from: s, reason: collision with root package name */
        final /* synthetic */ q1.r f4664s;

        /* renamed from: t, reason: collision with root package name */
        final /* synthetic */ q1.h f4665t;

        /* renamed from: u, reason: collision with root package name */
        final /* synthetic */ long f4666u;

        /* renamed from: v, reason: collision with root package name */
        final /* synthetic */ x1.j f4667v;

        /* renamed from: w, reason: collision with root package name */
        final /* synthetic */ x1.i f4668w;

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ long f4669x;

        /* renamed from: y, reason: collision with root package name */
        final /* synthetic */ int f4670y;

        /* renamed from: z, reason: collision with root package name */
        final /* synthetic */ boolean f4671z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, i0.k kVar, long j5, long j6, q1.p pVar, q1.r rVar, q1.h hVar, long j7, x1.j jVar, x1.i iVar, long j8, int i5, boolean z4, int i6, int i7, u3.l lVar, o2 o2Var, int i8, int i9, int i10) {
            super(2);
            this.f4659n = str;
            this.f4660o = kVar;
            this.f4661p = j5;
            this.f4662q = j6;
            this.f4663r = pVar;
            this.f4664s = rVar;
            this.f4665t = hVar;
            this.f4666u = j7;
            this.f4667v = jVar;
            this.f4668w = iVar;
            this.f4669x = j8;
            this.f4670y = i5;
            this.f4671z = z4;
            this.A = i6;
            this.B = i7;
            this.C = lVar;
            this.D = o2Var;
            this.E = i8;
            this.F = i9;
            this.G = i10;
        }

        public final void c(v.l lVar, int i5) {
            v.b(this.f4659n, this.f4660o, this.f4661p, this.f4662q, this.f4663r, this.f4664s, this.f4665t, this.f4666u, this.f4667v, this.f4668w, this.f4669x, this.f4670y, this.f4671z, this.A, this.B, this.C, this.D, lVar, x2.a(this.E | 1), x2.a(this.F), this.G);
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((v.l) obj, ((Number) obj2).intValue());
            return i3.x.f2830a;
        }
    }

    public static final void a(o2 o2Var, u3.p pVar, v.l lVar, int i5) {
        int i6;
        v.l lVarY = lVar.y(-460300127);
        if ((i5 & 6) == 0) {
            i6 = (lVarY.L(o2Var) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= lVarY.o(pVar) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && lVarY.C()) {
            lVarY.f();
        } else {
            if (v.v.L()) {
                v.v.U(-460300127, i6, -1, "androidx.compose.material3.ProvideTextStyle (Text.kt:346)");
            }
            s2 s2Var = f4654a;
            h0.c(s2Var.d(((o2) lVarY.q(s2Var)).I(o2Var)), pVar, lVarY, (i6 & 112) | t2.f5476i);
            if (v.v.L()) {
                v.v.T();
            }
        }
        r3 r3VarO = lVarY.O();
        if (r3VarO != null) {
            r3VarO.a(new b(o2Var, pVar, i5));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:271:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(java.lang.String r67, i0.k r68, long r69, long r71, q1.p r73, q1.r r74, q1.h r75, long r76, x1.j r78, x1.i r79, long r80, int r82, boolean r83, int r84, int r85, u3.l r86, n1.o2 r87, v.l r88, int r89, int r90, int r91) {
        /*
            Method dump skipped, instructions count: 1058
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.v.b(java.lang.String, i0.k, long, long, q1.p, q1.r, q1.h, long, x1.j, x1.i, long, int, boolean, int, int, u3.l, n1.o2, v.l, int, int, int):void");
    }
}
