package o0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final c f2374a;

    /* renamed from: b, reason: collision with root package name */
    public final c f2375b;

    /* renamed from: c, reason: collision with root package name */
    public final c f2376c;

    /* renamed from: d, reason: collision with root package name */
    public final float[] f2377d;

    public g(c cVar, c cVar2, c cVar3, float[] fArr) {
        this.f2374a = cVar;
        this.f2375b = cVar2;
        this.f2376c = cVar3;
        this.f2377d = fArr;
    }

    public long a(long j4) {
        float fH = n0.l.h(j4);
        float fG = n0.l.g(j4);
        float fE = n0.l.e(j4);
        float fD = n0.l.d(j4);
        c cVar = this.f2375b;
        long jD = cVar.d(fH, fG, fE);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jD >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD & 4294967295L));
        float fE2 = cVar.e(fH, fG, fE);
        float[] fArr = this.f2377d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fE2 *= fArr[2];
        }
        float f4 = fIntBitsToFloat;
        float f5 = fIntBitsToFloat2;
        return this.f2376c.f(f4, f5, fE2, fD, this.f2374a);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public g(o0.c r9, o0.c r10, int r11) {
        /*
            r8 = this;
            long r0 = r9.f2360b
            long r2 = o0.b.f2354a
            boolean r0 = o0.b.a(r0, r2)
            if (r0 == 0) goto Lf
            o0.c r0 = o0.j.a(r9)
            goto L10
        Lf:
            r0 = r9
        L10:
            long r4 = r10.f2360b
            boolean r1 = o0.b.a(r4, r2)
            if (r1 == 0) goto L1d
            o0.c r1 = o0.j.a(r10)
            goto L1e
        L1d:
            r1 = r10
        L1e:
            r4 = 3
            if (r11 != r4) goto L69
            long r5 = r9.f2360b
            boolean r11 = o0.b.a(r5, r2)
            long r5 = r10.f2360b
            boolean r2 = o0.b.a(r5, r2)
            if (r11 == 0) goto L32
            if (r2 == 0) goto L32
            goto L69
        L32:
            if (r11 != 0) goto L36
            if (r2 == 0) goto L69
        L36:
            if (r11 == 0) goto L39
            goto L3a
        L39:
            r9 = r10
        L3a:
            o0.q r9 = (o0.q) r9
            o0.s r9 = r9.f2398d
            float[] r3 = o0.j.f2383e
            if (r11 == 0) goto L47
            float[] r11 = r9.a()
            goto L48
        L47:
            r11 = r3
        L48:
            if (r2 == 0) goto L4e
            float[] r3 = r9.a()
        L4e:
            r9 = 0
            r2 = r11[r9]
            r5 = r3[r9]
            float r2 = r2 / r5
            r5 = 1
            r6 = r11[r5]
            r7 = r3[r5]
            float r6 = r6 / r7
            r7 = 2
            r11 = r11[r7]
            r3 = r3[r7]
            float r11 = r11 / r3
            float[] r3 = new float[r4]
            r3[r9] = r2
            r3[r5] = r6
            r3[r7] = r11
            goto L6a
        L69:
            r3 = 0
        L6a:
            r8.<init>(r10, r0, r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.g.<init>(o0.c, o0.c, int):void");
    }
}
