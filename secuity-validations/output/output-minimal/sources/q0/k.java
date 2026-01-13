package q0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class k {
    private static final f0 A;
    private static final c B;
    private static final c[] C;

    /* renamed from: a, reason: collision with root package name */
    public static final k f4196a = new k();

    /* renamed from: b, reason: collision with root package name */
    private static final float[] f4197b;

    /* renamed from: c, reason: collision with root package name */
    private static final float[] f4198c;

    /* renamed from: d, reason: collision with root package name */
    private static final float[] f4199d;

    /* renamed from: e, reason: collision with root package name */
    private static final g0 f4200e;

    /* renamed from: f, reason: collision with root package name */
    private static final g0 f4201f;

    /* renamed from: g, reason: collision with root package name */
    private static final g0 f4202g;

    /* renamed from: h, reason: collision with root package name */
    private static final g0 f4203h;

    /* renamed from: i, reason: collision with root package name */
    private static final f0 f4204i;

    /* renamed from: j, reason: collision with root package name */
    private static final f0 f4205j;

    /* renamed from: k, reason: collision with root package name */
    private static final f0 f4206k;

    /* renamed from: l, reason: collision with root package name */
    private static final f0 f4207l;

    /* renamed from: m, reason: collision with root package name */
    private static final f0 f4208m;

    /* renamed from: n, reason: collision with root package name */
    private static final f0 f4209n;

    /* renamed from: o, reason: collision with root package name */
    private static final f0 f4210o;

    /* renamed from: p, reason: collision with root package name */
    private static final f0 f4211p;

    /* renamed from: q, reason: collision with root package name */
    private static final f0 f4212q;

    /* renamed from: r, reason: collision with root package name */
    private static final f0 f4213r;

    /* renamed from: s, reason: collision with root package name */
    private static final f0 f4214s;

    /* renamed from: t, reason: collision with root package name */
    private static final f0 f4215t;

    /* renamed from: u, reason: collision with root package name */
    private static final f0 f4216u;

    /* renamed from: v, reason: collision with root package name */
    private static final f0 f4217v;

    /* renamed from: w, reason: collision with root package name */
    private static final c f4218w;

    /* renamed from: x, reason: collision with root package name */
    private static final c f4219x;

    /* renamed from: y, reason: collision with root package name */
    private static final f0 f4220y;

    /* renamed from: z, reason: collision with root package name */
    private static final f0 f4221z;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        f4197b = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        f4198c = fArr2;
        float[] fArr3 = {0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f};
        f4199d = fArr3;
        g0 g0Var = new g0(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 0.0d, 0.0d, 96, null);
        f4200e = g0Var;
        g0 g0Var2 = new g0(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 0.0d, 0.0d, 96, null);
        f4201f = g0Var2;
        g0 g0Var3 = new g0(-3.0d, 2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d);
        f4202g = g0Var3;
        g0 g0Var4 = new g0(-2.0d, -1.555223d, 1.860454d, 0.012683313515655966d, 18.8515625d, -18.6875d, 6.277394636015326d);
        f4203h = g0Var4;
        o oVar = o.f4233a;
        f0 f0Var = new f0("sRGB IEC61966-2.1", fArr, oVar.e(), g0Var, 0);
        f4204i = f0Var;
        f0 f0Var2 = new f0("sRGB IEC61966-2.1 (Linear)", fArr, oVar.e(), 1.0d, 0.0f, 1.0f, 1);
        f4205j = f0Var2;
        f0 f0Var3 = new f0("scRGB-nl IEC 61966-2-2:2003", fArr, oVar.e(), null, new n() { // from class: q0.e
            @Override // q0.n
            public final double a(double d5) {
                return k.k(d5);
            }
        }, new n() { // from class: q0.f
            @Override // q0.n
            public final double a(double d5) {
                return k.l(d5);
            }
        }, -0.799f, 2.399f, g0Var, 2);
        f4206k = f0Var3;
        f0 f0Var4 = new f0("scRGB IEC 61966-2-2:2003", fArr, oVar.e(), 1.0d, -0.5f, 7.499f, 3);
        f4207l = f0Var4;
        f0 f0Var5 = new f0("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, oVar.e(), new g0(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, 0.0d, 0.0d, 96, null), 4);
        f4208m = f0Var5;
        f0 f0Var6 = new f0("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, oVar.e(), new g0(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d, 0.0d, 0.0d, 96, null), 5);
        f4209n = f0Var6;
        f0 f0Var7 = new f0("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new i0(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        f4210o = f0Var7;
        f0 f0Var8 = new f0("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, oVar.e(), g0Var, 7);
        f4211p = f0Var8;
        f0 f0Var9 = new f0("NTSC (1953)", fArr2, oVar.a(), new g0(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, 0.0d, 0.0d, 96, null), 8);
        f4212q = f0Var9;
        f0 f0Var10 = new f0("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, oVar.e(), new g0(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, 0.0d, 0.0d, 96, null), 9);
        f4213r = f0Var10;
        f0 f0Var11 = new f0("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, oVar.e(), 2.2d, 0.0f, 1.0f, 10);
        f4214s = f0Var11;
        f0 f0Var12 = new f0("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, oVar.b(), new g0(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d, 0.0d, 0.0d, 96, null), 11);
        f4215t = f0Var12;
        f0 f0Var13 = new f0("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, oVar.d(), 1.0d, -65504.0f, 65504.0f, 12);
        f4216u = f0Var13;
        f0 f0Var14 = new f0("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, oVar.d(), 1.0d, -65504.0f, 65504.0f, 13);
        f4217v = f0Var14;
        j0 j0Var = new j0("Generic XYZ", 14);
        f4218w = j0Var;
        p pVar = new p("Generic L*a*b*", 15);
        f4219x = pVar;
        f0 f0Var15 = new f0("None", fArr, oVar.e(), g0Var2, 16);
        f4220y = f0Var15;
        f0 f0Var16 = new f0("Hybrid Log Gamma encoding", fArr3, oVar.e(), null, new n() { // from class: q0.g
            @Override // q0.n
            public final double a(double d5) {
                return k.g(d5);
            }
        }, new n() { // from class: q0.h
            @Override // q0.n
            public final double a(double d5) {
                return k.h(d5);
            }
        }, 0.0f, 1.0f, g0Var3, 17);
        f4221z = f0Var16;
        f0 f0Var17 = new f0("Perceptual Quantizer encoding", fArr3, oVar.e(), null, new n() { // from class: q0.i
            @Override // q0.n
            public final double a(double d5) {
                return k.i(d5);
            }
        }, new n() { // from class: q0.j
            @Override // q0.n
            public final double a(double d5) {
                return k.j(d5);
            }
        }, 0.0f, 1.0f, g0Var4, 18);
        A = f0Var17;
        q qVar = new q("Oklab", 19);
        B = qVar;
        C = new c[]{f0Var, f0Var2, f0Var3, f0Var4, f0Var5, f0Var6, f0Var7, f0Var8, f0Var9, f0Var10, f0Var11, f0Var12, f0Var13, f0Var14, j0Var, pVar, f0Var15, f0Var16, f0Var17, qVar};
    }

    private k() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double g(double d5) {
        return f4196a.u(f4202g, d5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double h(double d5) {
        return f4196a.t(f4202g, d5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double i(double d5) {
        return f4196a.w(f4203h, d5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double j(double d5) {
        return f4196a.v(f4203h, d5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double k(double d5) {
        return d.a(d5, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 2.4d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double l(double d5) {
        return d.b(d5, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 2.4d);
    }

    public final c m() {
        return f4219x;
    }

    public final c[] n() {
        return C;
    }

    public final float[] o() {
        return f4198c;
    }

    public final c p() {
        return B;
    }

    public final f0 q() {
        return f4204i;
    }

    public final float[] r() {
        return f4197b;
    }

    public final f0 s() {
        return f4220y;
    }

    public final double t(g0 g0Var, double d5) {
        double d6 = d5 < 0.0d ? -1.0d : 1.0d;
        double d7 = d5 * d6;
        double dA = g0Var.a();
        double dB = g0Var.b();
        double dC = g0Var.c();
        double d8 = g0Var.d();
        double dE = g0Var.e();
        double d9 = dA * d7;
        return (g0Var.f() + 1.0d) * d6 * (d9 <= 1.0d ? Math.pow(d9, dB) : Math.exp((d7 - dE) * dC) + d8);
    }

    public final double u(g0 g0Var, double d5) {
        double d6 = d5 < 0.0d ? -1.0d : 1.0d;
        double dA = 1.0d / g0Var.a();
        double dB = 1.0d / g0Var.b();
        double dC = 1.0d / g0Var.c();
        double d7 = g0Var.d();
        double dE = g0Var.e();
        double dF = (d5 * d6) / (g0Var.f() + 1.0d);
        return d6 * (dF <= 1.0d ? dA * Math.pow(dF, dB) : (dC * Math.log(dF - d7)) + dE);
    }

    public final double v(g0 g0Var, double d5) {
        double d6 = d5 < 0.0d ? -1.0d : 1.0d;
        double d7 = d5 * d6;
        return d6 * Math.pow(y3.g.c(g0Var.a() + (g0Var.b() * Math.pow(d7, g0Var.c())), 0.0d) / (g0Var.d() + (g0Var.e() * Math.pow(d7, g0Var.c()))), g0Var.f());
    }

    public final double w(g0 g0Var, double d5) {
        double d6 = d5 < 0.0d ? -1.0d : 1.0d;
        double d7 = d5 * d6;
        double d8 = -g0Var.a();
        double d9 = g0Var.d();
        double dF = 1.0d / g0Var.f();
        return d6 * Math.pow(Math.max(d8 + (d9 * Math.pow(d7, dF)), 0.0d) / (g0Var.b() + ((-g0Var.e()) * Math.pow(d7, dF))), 1.0d / g0Var.c());
    }
}
