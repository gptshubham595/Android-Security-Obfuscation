package n0;

import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final Path f2262a;

    /* renamed from: b, reason: collision with root package name */
    public RectF f2263b;

    /* renamed from: c, reason: collision with root package name */
    public float[] f2264c;

    public g(Path path) {
        this.f2262a = path;
    }

    public static void a(g gVar, m0.d dVar) {
        if (gVar.f2263b == null) {
            gVar.f2263b = new RectF();
        }
        RectF rectF = gVar.f2263b;
        p3.g.b(rectF);
        float f4 = dVar.f2141a;
        long j4 = dVar.f2148h;
        long j5 = dVar.f2147g;
        long j6 = dVar.f2146f;
        long j7 = dVar.f2145e;
        rectF.set(f4, dVar.f2142b, dVar.f2143c, dVar.f2144d);
        if (gVar.f2264c == null) {
            gVar.f2264c = new float[8];
        }
        float[] fArr = gVar.f2264c;
        p3.g.b(fArr);
        fArr[0] = Float.intBitsToFloat((int) (j7 >> 32));
        fArr[1] = Float.intBitsToFloat((int) (j7 & 4294967295L));
        fArr[2] = Float.intBitsToFloat((int) (j6 >> 32));
        fArr[3] = Float.intBitsToFloat((int) (j6 & 4294967295L));
        fArr[4] = Float.intBitsToFloat((int) (j5 >> 32));
        fArr[5] = Float.intBitsToFloat((int) (j5 & 4294967295L));
        fArr[6] = Float.intBitsToFloat((int) (j4 >> 32));
        fArr[7] = Float.intBitsToFloat((int) (j4 & 4294967295L));
        Path path = gVar.f2262a;
        RectF rectF2 = gVar.f2263b;
        p3.g.b(rectF2);
        float[] fArr2 = gVar.f2264c;
        p3.g.b(fArr2);
        path.addRoundRect(rectF2, fArr2, Path.Direction.CCW);
    }

    public final void b() {
        this.f2262a.reset();
    }
}
