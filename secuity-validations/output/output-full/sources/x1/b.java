package x1;

import i.p0;
import w1.g;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final float[] f3746a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};

    /* renamed from: b, reason: collision with root package name */
    public static volatile p0 f3747b = new p0();

    /* renamed from: c, reason: collision with root package name */
    public static final Object[] f3748c;

    static {
        Object[] objArr = new Object[0];
        f3748c = objArr;
        synchronized (objArr) {
            f3747b.c((int) 115.0f, new d(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            f3747b.c((int) 130.0f, new d(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            f3747b.c((int) 150.0f, new d(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            f3747b.c((int) 180.0f, new d(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            f3747b.c((int) 200.0f, new d(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((f3747b.f1563d[0] / 100.0f) - 0.01f > 1.03f) {
            return;
        }
        g.b("You should only apply non-linear scaling to font scales > 1");
    }

    public static a a(float f4) {
        float f5;
        a dVar;
        float[] fArr = f3746a;
        if (f4 < 1.03f) {
            return null;
        }
        int i4 = (int) (f4 * 100.0f);
        a aVar = (a) f3747b.b(i4);
        if (aVar != null) {
            return aVar;
        }
        p0 p0Var = f3747b;
        int iA = j.a.a(p0Var.f1563d, p0Var.f1565f, i4);
        if (iA >= 0) {
            return (a) f3747b.d(iA);
        }
        int i5 = -(iA + 1);
        int i6 = i5 - 1;
        if (i5 >= f3747b.f1565f) {
            d dVar2 = new d(new float[]{1.0f}, new float[]{f4});
            b(f4, dVar2);
            return dVar2;
        }
        if (i6 < 0) {
            dVar = new d(fArr, fArr);
            f5 = 1.0f;
        } else {
            f5 = f3747b.f1563d[i6] / 100.0f;
            dVar = (a) f3747b.d(i6);
        }
        float f6 = f3747b.f1563d[i5] / 100.0f;
        float fMax = (Math.max(0.0f, Math.min(1.0f, f5 == f6 ? 0.0f : (f4 - f5) / (f6 - f5))) * 1.0f) + 0.0f;
        a aVar2 = (a) f3747b.d(i5);
        float[] fArr2 = new float[9];
        for (int i7 = 0; i7 < 9; i7++) {
            float f7 = fArr[i7];
            float fB = dVar.b(f7);
            fArr2[i7] = ((aVar2.b(f7) - fB) * fMax) + fB;
        }
        d dVar3 = new d(fArr, fArr2);
        b(f4, dVar3);
        return dVar3;
    }

    public static void b(float f4, d dVar) {
        synchronized (f3748c) {
            p0 p0VarA = f3747b.clone();
            p0VarA.c((int) (f4 * 100.0f), dVar);
            f3747b = p0VarA;
        }
    }
}
