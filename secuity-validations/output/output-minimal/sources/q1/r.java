package q1;

import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class r implements Comparable {
    private static final r A;
    private static final r B;
    private static final r C;
    private static final r D;
    private static final r E;
    private static final r F;
    private static final List G;

    /* renamed from: n, reason: collision with root package name */
    public static final a f4314n = new a(null);

    /* renamed from: o, reason: collision with root package name */
    private static final r f4315o;

    /* renamed from: p, reason: collision with root package name */
    private static final r f4316p;

    /* renamed from: q, reason: collision with root package name */
    private static final r f4317q;

    /* renamed from: r, reason: collision with root package name */
    private static final r f4318r;

    /* renamed from: s, reason: collision with root package name */
    private static final r f4319s;

    /* renamed from: t, reason: collision with root package name */
    private static final r f4320t;

    /* renamed from: u, reason: collision with root package name */
    private static final r f4321u;

    /* renamed from: v, reason: collision with root package name */
    private static final r f4322v;

    /* renamed from: w, reason: collision with root package name */
    private static final r f4323w;

    /* renamed from: x, reason: collision with root package name */
    private static final r f4324x;

    /* renamed from: y, reason: collision with root package name */
    private static final r f4325y;

    /* renamed from: z, reason: collision with root package name */
    private static final r f4326z;

    /* renamed from: m, reason: collision with root package name */
    private final int f4327m;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final r a() {
            return r.D;
        }

        public final r b() {
            return r.B;
        }

        public final r c() {
            return r.A;
        }

        public final r d() {
            return r.f4320t;
        }

        private a() {
        }
    }

    static {
        r rVar = new r(100);
        f4315o = rVar;
        r rVar2 = new r(200);
        f4316p = rVar2;
        r rVar3 = new r(300);
        f4317q = rVar3;
        r rVar4 = new r(400);
        f4318r = rVar4;
        r rVar5 = new r(500);
        f4319s = rVar5;
        r rVar6 = new r(600);
        f4320t = rVar6;
        r rVar7 = new r(700);
        f4321u = rVar7;
        r rVar8 = new r(800);
        f4322v = rVar8;
        r rVar9 = new r(900);
        f4323w = rVar9;
        f4324x = rVar;
        f4325y = rVar2;
        f4326z = rVar3;
        A = rVar4;
        B = rVar5;
        C = rVar6;
        D = rVar7;
        E = rVar8;
        F = rVar9;
        G = j3.q.n(rVar, rVar2, rVar3, rVar4, rVar5, rVar6, rVar7, rVar8, rVar9);
    }

    public r(int i5) {
        this.f4327m = i5;
        boolean z4 = false;
        if (1 <= i5 && i5 < 1001) {
            z4 = true;
        }
        if (z4) {
            return;
        }
        s1.a.a("Font weight can be in range [1, 1000]. Current value: " + i5);
    }

    @Override // java.lang.Comparable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(r rVar) {
        return v3.n.f(this.f4327m, rVar.f4327m);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && this.f4327m == ((r) obj).f4327m;
    }

    public final int f() {
        return this.f4327m;
    }

    public int hashCode() {
        return this.f4327m;
    }

    public String toString() {
        return "FontWeight(weight=" + this.f4327m + ')';
    }
}
