package androidx.compose.ui.graphics;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final a f254a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private static final int f255b = D(0);

    /* renamed from: c, reason: collision with root package name */
    private static final int f256c = D(1);

    /* renamed from: d, reason: collision with root package name */
    private static final int f257d = D(2);

    /* renamed from: e, reason: collision with root package name */
    private static final int f258e = D(3);

    /* renamed from: f, reason: collision with root package name */
    private static final int f259f = D(4);

    /* renamed from: g, reason: collision with root package name */
    private static final int f260g = D(5);

    /* renamed from: h, reason: collision with root package name */
    private static final int f261h = D(6);

    /* renamed from: i, reason: collision with root package name */
    private static final int f262i = D(7);

    /* renamed from: j, reason: collision with root package name */
    private static final int f263j = D(8);

    /* renamed from: k, reason: collision with root package name */
    private static final int f264k = D(9);

    /* renamed from: l, reason: collision with root package name */
    private static final int f265l = D(10);

    /* renamed from: m, reason: collision with root package name */
    private static final int f266m = D(11);

    /* renamed from: n, reason: collision with root package name */
    private static final int f267n = D(12);

    /* renamed from: o, reason: collision with root package name */
    private static final int f268o = D(13);

    /* renamed from: p, reason: collision with root package name */
    private static final int f269p = D(14);

    /* renamed from: q, reason: collision with root package name */
    private static final int f270q = D(15);

    /* renamed from: r, reason: collision with root package name */
    private static final int f271r = D(16);

    /* renamed from: s, reason: collision with root package name */
    private static final int f272s = D(17);

    /* renamed from: t, reason: collision with root package name */
    private static final int f273t = D(18);

    /* renamed from: u, reason: collision with root package name */
    private static final int f274u = D(19);

    /* renamed from: v, reason: collision with root package name */
    private static final int f275v = D(20);

    /* renamed from: w, reason: collision with root package name */
    private static final int f276w = D(21);

    /* renamed from: x, reason: collision with root package name */
    private static final int f277x = D(22);

    /* renamed from: y, reason: collision with root package name */
    private static final int f278y = D(23);

    /* renamed from: z, reason: collision with root package name */
    private static final int f279z = D(24);
    private static final int A = D(25);
    private static final int B = D(26);
    private static final int C = D(27);
    private static final int D = D(28);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final int A() {
            return c.f262i;
        }

        public final int B() {
            return c.f258e;
        }

        public final int C() {
            return c.f266m;
        }

        public final int a() {
            return c.f255b;
        }

        public final int b() {
            return c.C;
        }

        public final int c() {
            return c.f274u;
        }

        public final int d() {
            return c.f273t;
        }

        public final int e() {
            return c.f271r;
        }

        public final int f() {
            return c.f277x;
        }

        public final int g() {
            return c.f257d;
        }

        public final int h() {
            return c.f265l;
        }

        public final int i() {
            return c.f261h;
        }

        public final int j() {
            return c.f263j;
        }

        public final int k() {
            return c.f259f;
        }

        public final int l() {
            return c.f278y;
        }

        public final int m() {
            return c.f275v;
        }

        public final int n() {
            return c.A;
        }

        public final int o() {
            return c.f272s;
        }

        public final int p() {
            return c.D;
        }

        public final int q() {
            return c.f268o;
        }

        public final int r() {
            return c.f279z;
        }

        public final int s() {
            return c.f270q;
        }

        public final int t() {
            return c.f267n;
        }

        public final int u() {
            return c.B;
        }

        public final int v() {
            return c.f269p;
        }

        public final int w() {
            return c.f276w;
        }

        public final int x() {
            return c.f256c;
        }

        public final int y() {
            return c.f264k;
        }

        public final int z() {
            return c.f260g;
        }

        private a() {
        }
    }

    public static final boolean E(int i5, int i6) {
        return i5 == i6;
    }

    public static int F(int i5) {
        return Integer.hashCode(i5);
    }

    public static String G(int i5) {
        return E(i5, f255b) ? "Clear" : E(i5, f256c) ? "Src" : E(i5, f257d) ? "Dst" : E(i5, f258e) ? "SrcOver" : E(i5, f259f) ? "DstOver" : E(i5, f260g) ? "SrcIn" : E(i5, f261h) ? "DstIn" : E(i5, f262i) ? "SrcOut" : E(i5, f263j) ? "DstOut" : E(i5, f264k) ? "SrcAtop" : E(i5, f265l) ? "DstAtop" : E(i5, f266m) ? "Xor" : E(i5, f267n) ? "Plus" : E(i5, f268o) ? "Modulate" : E(i5, f269p) ? "Screen" : E(i5, f270q) ? "Overlay" : E(i5, f271r) ? "Darken" : E(i5, f272s) ? "Lighten" : E(i5, f273t) ? "ColorDodge" : E(i5, f274u) ? "ColorBurn" : E(i5, f275v) ? "HardLight" : E(i5, f276w) ? "Softlight" : E(i5, f277x) ? "Difference" : E(i5, f278y) ? "Exclusion" : E(i5, f279z) ? "Multiply" : E(i5, A) ? "Hue" : E(i5, B) ? "Saturation" : E(i5, C) ? "Color" : E(i5, D) ? "Luminosity" : "Unknown";
    }

    public static int D(int i5) {
        return i5;
    }
}
