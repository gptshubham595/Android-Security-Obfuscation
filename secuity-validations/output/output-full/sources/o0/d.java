package o0;

import c1.q1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final float[] f2362a;

    /* renamed from: b, reason: collision with root package name */
    public static final float[] f2363b;

    /* renamed from: c, reason: collision with root package name */
    public static final r f2364c;

    /* renamed from: d, reason: collision with root package name */
    public static final r f2365d;

    /* renamed from: e, reason: collision with root package name */
    public static final q f2366e;

    /* renamed from: f, reason: collision with root package name */
    public static final k f2367f;

    /* renamed from: g, reason: collision with root package name */
    public static final q f2368g;

    /* renamed from: h, reason: collision with root package name */
    public static final l f2369h;

    /* renamed from: i, reason: collision with root package name */
    public static final c[] f2370i;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        f2362a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        f2363b = fArr2;
        float[] fArr3 = {0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f};
        r rVar = new r(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        r rVar2 = new r(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        r rVar3 = new r(-3.0d, 2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d);
        f2364c = rVar3;
        r rVar4 = new r(-2.0d, -1.555223d, 1.860454d, 0.012683313515655966d, 18.8515625d, -18.6875d, 6.277394636015326d);
        f2365d = rVar4;
        s sVar = j.f2382d;
        q qVar = new q("sRGB IEC61966-2.1", fArr, sVar, rVar, 0);
        f2366e = qVar;
        q qVar2 = new q("sRGB IEC61966-2.1 (Linear)", fArr, sVar, 1.0d, 0.0f, 1.0f, 1);
        q qVar3 = new q("scRGB-nl IEC 61966-2-2:2003", fArr, sVar, null, new q1(3), new q1(4), -0.799f, 2.399f, rVar, 2);
        q qVar4 = new q("scRGB IEC 61966-2-2:2003", fArr, sVar, 1.0d, -0.5f, 7.499f, 3);
        q qVar5 = new q("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, sVar, new r(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        q qVar6 = new q("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, sVar, new r(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        q qVar7 = new q("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new s(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        q qVar8 = new q("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, sVar, rVar, 7);
        q qVar9 = new q("NTSC (1953)", fArr2, j.f2379a, new r(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        q qVar10 = new q("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, sVar, new r(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        q qVar11 = new q("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, sVar, 2.2d, 0.0f, 1.0f, 10);
        q qVar12 = new q("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, j.f2380b, new r(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        s sVar2 = j.f2381c;
        q qVar13 = new q("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, sVar2, 1.0d, -65504.0f, 65504.0f, 12);
        q qVar14 = new q("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, sVar2, 1.0d, -65504.0f, 65504.0f, 13);
        k kVar = new k(14, 1, b.f2355b, "Generic XYZ");
        long j4 = b.f2356c;
        k kVar2 = new k(15, 0, j4, "Generic L*a*b*");
        f2367f = kVar2;
        q qVar15 = new q("None", fArr, sVar, rVar2, 16);
        f2368g = qVar15;
        q qVar16 = new q("Hybrid Log Gamma encoding", fArr3, sVar, null, new q1(5), new q1(6), 0.0f, 1.0f, rVar3, 17);
        q qVar17 = new q("Perceptual Quantizer encoding", fArr3, sVar, null, new q1(7), new q1(8), 0.0f, 1.0f, rVar4, 18);
        l lVar = new l("Oklab", j4, 19);
        f2369h = lVar;
        f2370i = new c[]{qVar, qVar2, qVar3, qVar4, qVar5, qVar6, qVar7, qVar8, qVar9, qVar10, qVar11, qVar12, qVar13, qVar14, kVar, kVar2, qVar15, qVar16, qVar17, lVar};
    }

    public static double a(r rVar, double d5) {
        double d6 = d5 < 0.0d ? -1.0d : 1.0d;
        double d7 = d5 * d6;
        double d8 = rVar.f2411b;
        double d9 = rVar.f2412c;
        double d10 = rVar.f2413d;
        double d11 = rVar.f2414e;
        double d12 = rVar.f2415f;
        double d13 = d8 * d7;
        return (rVar.f2416g + 1.0d) * d6 * (d13 <= 1.0d ? Math.pow(d13, d9) : Math.exp((d7 - d12) * d10) + d11);
    }

    public static double b(r rVar, double d5) {
        double d6 = d5 < 0.0d ? -1.0d : 1.0d;
        double d7 = 1.0d / rVar.f2411b;
        double d8 = 1.0d / rVar.f2412c;
        double d9 = 1.0d / rVar.f2413d;
        double d10 = rVar.f2414e;
        double d11 = rVar.f2415f;
        double d12 = (d5 * d6) / (rVar.f2416g + 1.0d);
        return d6 * (d12 <= 1.0d ? Math.pow(d12, d8) * d7 : (Math.log(d12 - d10) * d9) + d11);
    }

    public static double c(r rVar, double d5) {
        double d6 = d5 < 0.0d ? -1.0d : 1.0d;
        double d7 = d5 * d6;
        double d8 = rVar.f2411b;
        double d9 = rVar.f2413d;
        double dPow = (Math.pow(d7, d9) * rVar.f2412c) + d8;
        return Math.pow((dPow >= 0.0d ? dPow : 0.0d) / ((Math.pow(d7, d9) * rVar.f2415f) + rVar.f2414e), rVar.f2416g) * d6;
    }

    public static double d(r rVar, double d5) {
        double d6 = d5 < 0.0d ? -1.0d : 1.0d;
        double d7 = d5 * d6;
        double d8 = -rVar.f2411b;
        double d9 = rVar.f2414e;
        double d10 = 1.0d / rVar.f2416g;
        return Math.pow(Math.max((Math.pow(d7, d10) * d9) + d8, 0.0d) / ((Math.pow(d7, d10) * (-rVar.f2415f)) + rVar.f2412c), 1.0d / rVar.f2413d) * d6;
    }
}
