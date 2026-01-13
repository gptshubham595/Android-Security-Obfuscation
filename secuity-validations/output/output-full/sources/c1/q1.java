package c1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final /* synthetic */ class q1 implements o0.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f808a;

    @Override // o0.i
    public double a(double d5) {
        switch (this.f808a) {
            case 3:
                double d6 = d5 < 0.0d ? -d5 : d5;
                return Math.copySign(d6 >= 0.0031308049535603718d ? (Math.pow(d6, 0.4166666666666667d) - 0.05213270142180095d) / 0.9478672985781991d : d6 / 0.07739938080495357d, d5);
            case 4:
                double d7 = d5 < 0.0d ? -d5 : d5;
                return Math.copySign(d7 >= 0.04045d ? Math.pow((0.9478672985781991d * d7) + 0.05213270142180095d, 2.4d) : d7 * 0.07739938080495357d, d5);
            case 5:
                float[] fArr = o0.d.f2362a;
                return o0.d.b(o0.d.f2364c, d5);
            case 6:
                float[] fArr2 = o0.d.f2362a;
                return o0.d.a(o0.d.f2364c, d5);
            case 7:
                float[] fArr3 = o0.d.f2362a;
                return o0.d.d(o0.d.f2365d, d5);
            case 8:
                float[] fArr4 = o0.d.f2362a;
                return o0.d.c(o0.d.f2365d, d5);
            default:
                return d5;
        }
    }
}
