package o0;

import n0.v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f extends g {

    /* renamed from: e, reason: collision with root package name */
    public final q f2371e;

    /* renamed from: f, reason: collision with root package name */
    public final q f2372f;

    /* renamed from: g, reason: collision with root package name */
    public final float[] f2373g;

    public f(q qVar, q qVar2) {
        float[] fArrG;
        super(qVar2, qVar, qVar2, null);
        this.f2371e = qVar;
        this.f2372f = qVar2;
        float[] fArr = a.f2352b.f2353a;
        s sVar = qVar.f2398d;
        float[] fArr2 = qVar.f2403i;
        s sVar2 = qVar2.f2398d;
        float[] fArr3 = qVar2.f2404j;
        if (j.d(sVar, sVar2)) {
            fArrG = j.g(fArr3, fArr2);
        } else {
            float[] fArrA = sVar.a();
            float[] fArrA2 = sVar2.a();
            s sVar3 = j.f2380b;
            fArrG = j.g(j.d(sVar2, sVar3) ? fArr3 : j.f(j.g(j.c(fArr, fArrA2, new float[]{0.964212f, 1.0f, 0.825188f}), qVar2.f2403i)), j.d(sVar, sVar3) ? fArr2 : j.g(j.c(fArr, fArrA, new float[]{0.964212f, 1.0f, 0.825188f}), fArr2));
        }
        this.f2373g = fArrG;
    }

    @Override // o0.g
    public final long a(long j4) {
        float fH = n0.l.h(j4);
        float fG = n0.l.g(j4);
        float fE = n0.l.e(j4);
        float fD = n0.l.d(j4);
        m mVar = this.f2371e.f2408n;
        float fA = (float) mVar.a(fH);
        float fA2 = (float) mVar.a(fG);
        float fA3 = (float) mVar.a(fE);
        float[] fArr = this.f2373g;
        float f4 = (fArr[6] * fA3) + (fArr[3] * fA2) + (fArr[0] * fA);
        float f5 = (fArr[7] * fA3) + (fArr[4] * fA2) + (fArr[1] * fA);
        float f6 = (fArr[8] * fA3) + (fArr[5] * fA2) + (fArr[2] * fA);
        q qVar = this.f2372f;
        float fA4 = (float) qVar.f2406l.a(f4);
        m mVar2 = qVar.f2406l;
        return v.a(fA4, (float) mVar2.a(f5), (float) mVar2.a(f6), fD, qVar);
    }
}
