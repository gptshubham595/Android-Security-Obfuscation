package o0;

import c1.q1;
import java.util.Arrays;
import n0.v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class q extends c {

    /* renamed from: p, reason: collision with root package name */
    public static final q1 f2397p = new q1(9);

    /* renamed from: d, reason: collision with root package name */
    public final s f2398d;

    /* renamed from: e, reason: collision with root package name */
    public final float f2399e;

    /* renamed from: f, reason: collision with root package name */
    public final float f2400f;

    /* renamed from: g, reason: collision with root package name */
    public final r f2401g;

    /* renamed from: h, reason: collision with root package name */
    public final float[] f2402h;

    /* renamed from: i, reason: collision with root package name */
    public final float[] f2403i;

    /* renamed from: j, reason: collision with root package name */
    public final float[] f2404j;

    /* renamed from: k, reason: collision with root package name */
    public final i f2405k;

    /* renamed from: l, reason: collision with root package name */
    public final m f2406l;

    /* renamed from: m, reason: collision with root package name */
    public final i f2407m;

    /* renamed from: n, reason: collision with root package name */
    public final m f2408n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f2409o;

    public q(String str, float[] fArr, s sVar, final r rVar, int i4) {
        i iVar;
        i iVar2;
        double d5 = rVar.f2410a;
        boolean z4 = d5 == -3.0d;
        double d6 = rVar.f2416g;
        double d7 = rVar.f2415f;
        if (z4) {
            final int i5 = 4;
            iVar = new i() { // from class: o0.o
                @Override // o0.i
                public final double a(double d8) {
                    int i6 = i5;
                    r rVar2 = rVar;
                    switch (i6) {
                        case 0:
                            float[] fArr2 = d.f2362a;
                            return d.a(rVar2, d8);
                        case 1:
                            float[] fArr3 = d.f2362a;
                            return d.c(rVar2, d8);
                        case 2:
                            double d9 = rVar2.f2411b;
                            return d8 >= rVar2.f2414e ? Math.pow((d9 * d8) + rVar2.f2412c, rVar2.f2410a) : d8 * rVar2.f2413d;
                        case 3:
                            double d10 = rVar2.f2411b;
                            double d11 = rVar2.f2412c;
                            double d12 = rVar2.f2413d;
                            return d8 >= rVar2.f2414e ? Math.pow((d10 * d8) + d11, rVar2.f2410a) + rVar2.f2415f : (d12 * d8) + rVar2.f2416g;
                        case 4:
                            float[] fArr4 = d.f2362a;
                            return d.b(rVar2, d8);
                        case 5:
                            float[] fArr5 = d.f2362a;
                            return d.d(rVar2, d8);
                        case 6:
                            double d13 = rVar2.f2411b;
                            double d14 = rVar2.f2412c;
                            double d15 = rVar2.f2413d;
                            return d8 >= rVar2.f2414e * d15 ? (Math.pow(d8, 1.0d / rVar2.f2410a) - d14) / d13 : d8 / d15;
                        default:
                            double d16 = rVar2.f2411b;
                            double d17 = rVar2.f2412c;
                            double d18 = rVar2.f2413d;
                            return d8 >= rVar2.f2414e * d18 ? (Math.pow(d8 - rVar2.f2415f, 1.0d / rVar2.f2410a) - d17) / d16 : (d8 - rVar2.f2416g) / d18;
                    }
                }
            };
        } else if (d5 == -2.0d) {
            final int i6 = 5;
            iVar = new i() { // from class: o0.o
                @Override // o0.i
                public final double a(double d8) {
                    int i62 = i6;
                    r rVar2 = rVar;
                    switch (i62) {
                        case 0:
                            float[] fArr2 = d.f2362a;
                            return d.a(rVar2, d8);
                        case 1:
                            float[] fArr3 = d.f2362a;
                            return d.c(rVar2, d8);
                        case 2:
                            double d9 = rVar2.f2411b;
                            return d8 >= rVar2.f2414e ? Math.pow((d9 * d8) + rVar2.f2412c, rVar2.f2410a) : d8 * rVar2.f2413d;
                        case 3:
                            double d10 = rVar2.f2411b;
                            double d11 = rVar2.f2412c;
                            double d12 = rVar2.f2413d;
                            return d8 >= rVar2.f2414e ? Math.pow((d10 * d8) + d11, rVar2.f2410a) + rVar2.f2415f : (d12 * d8) + rVar2.f2416g;
                        case 4:
                            float[] fArr4 = d.f2362a;
                            return d.b(rVar2, d8);
                        case 5:
                            float[] fArr5 = d.f2362a;
                            return d.d(rVar2, d8);
                        case 6:
                            double d13 = rVar2.f2411b;
                            double d14 = rVar2.f2412c;
                            double d15 = rVar2.f2413d;
                            return d8 >= rVar2.f2414e * d15 ? (Math.pow(d8, 1.0d / rVar2.f2410a) - d14) / d13 : d8 / d15;
                        default:
                            double d16 = rVar2.f2411b;
                            double d17 = rVar2.f2412c;
                            double d18 = rVar2.f2413d;
                            return d8 >= rVar2.f2414e * d18 ? (Math.pow(d8 - rVar2.f2415f, 1.0d / rVar2.f2410a) - d17) / d16 : (d8 - rVar2.f2416g) / d18;
                    }
                }
            };
        } else if (d7 == 0.0d && d6 == 0.0d) {
            final int i7 = 6;
            iVar = new i() { // from class: o0.o
                @Override // o0.i
                public final double a(double d8) {
                    int i62 = i7;
                    r rVar2 = rVar;
                    switch (i62) {
                        case 0:
                            float[] fArr2 = d.f2362a;
                            return d.a(rVar2, d8);
                        case 1:
                            float[] fArr3 = d.f2362a;
                            return d.c(rVar2, d8);
                        case 2:
                            double d9 = rVar2.f2411b;
                            return d8 >= rVar2.f2414e ? Math.pow((d9 * d8) + rVar2.f2412c, rVar2.f2410a) : d8 * rVar2.f2413d;
                        case 3:
                            double d10 = rVar2.f2411b;
                            double d11 = rVar2.f2412c;
                            double d12 = rVar2.f2413d;
                            return d8 >= rVar2.f2414e ? Math.pow((d10 * d8) + d11, rVar2.f2410a) + rVar2.f2415f : (d12 * d8) + rVar2.f2416g;
                        case 4:
                            float[] fArr4 = d.f2362a;
                            return d.b(rVar2, d8);
                        case 5:
                            float[] fArr5 = d.f2362a;
                            return d.d(rVar2, d8);
                        case 6:
                            double d13 = rVar2.f2411b;
                            double d14 = rVar2.f2412c;
                            double d15 = rVar2.f2413d;
                            return d8 >= rVar2.f2414e * d15 ? (Math.pow(d8, 1.0d / rVar2.f2410a) - d14) / d13 : d8 / d15;
                        default:
                            double d16 = rVar2.f2411b;
                            double d17 = rVar2.f2412c;
                            double d18 = rVar2.f2413d;
                            return d8 >= rVar2.f2414e * d18 ? (Math.pow(d8 - rVar2.f2415f, 1.0d / rVar2.f2410a) - d17) / d16 : (d8 - rVar2.f2416g) / d18;
                    }
                }
            };
        } else {
            final int i8 = 7;
            iVar = new i() { // from class: o0.o
                @Override // o0.i
                public final double a(double d8) {
                    int i62 = i8;
                    r rVar2 = rVar;
                    switch (i62) {
                        case 0:
                            float[] fArr2 = d.f2362a;
                            return d.a(rVar2, d8);
                        case 1:
                            float[] fArr3 = d.f2362a;
                            return d.c(rVar2, d8);
                        case 2:
                            double d9 = rVar2.f2411b;
                            return d8 >= rVar2.f2414e ? Math.pow((d9 * d8) + rVar2.f2412c, rVar2.f2410a) : d8 * rVar2.f2413d;
                        case 3:
                            double d10 = rVar2.f2411b;
                            double d11 = rVar2.f2412c;
                            double d12 = rVar2.f2413d;
                            return d8 >= rVar2.f2414e ? Math.pow((d10 * d8) + d11, rVar2.f2410a) + rVar2.f2415f : (d12 * d8) + rVar2.f2416g;
                        case 4:
                            float[] fArr4 = d.f2362a;
                            return d.b(rVar2, d8);
                        case 5:
                            float[] fArr5 = d.f2362a;
                            return d.d(rVar2, d8);
                        case 6:
                            double d13 = rVar2.f2411b;
                            double d14 = rVar2.f2412c;
                            double d15 = rVar2.f2413d;
                            return d8 >= rVar2.f2414e * d15 ? (Math.pow(d8, 1.0d / rVar2.f2410a) - d14) / d13 : d8 / d15;
                        default:
                            double d16 = rVar2.f2411b;
                            double d17 = rVar2.f2412c;
                            double d18 = rVar2.f2413d;
                            return d8 >= rVar2.f2414e * d18 ? (Math.pow(d8 - rVar2.f2415f, 1.0d / rVar2.f2410a) - d17) / d16 : (d8 - rVar2.f2416g) / d18;
                    }
                }
            };
        }
        if (d5 == -3.0d) {
            final int i9 = 0;
            iVar2 = new i() { // from class: o0.o
                @Override // o0.i
                public final double a(double d8) {
                    int i62 = i9;
                    r rVar2 = rVar;
                    switch (i62) {
                        case 0:
                            float[] fArr2 = d.f2362a;
                            return d.a(rVar2, d8);
                        case 1:
                            float[] fArr3 = d.f2362a;
                            return d.c(rVar2, d8);
                        case 2:
                            double d9 = rVar2.f2411b;
                            return d8 >= rVar2.f2414e ? Math.pow((d9 * d8) + rVar2.f2412c, rVar2.f2410a) : d8 * rVar2.f2413d;
                        case 3:
                            double d10 = rVar2.f2411b;
                            double d11 = rVar2.f2412c;
                            double d12 = rVar2.f2413d;
                            return d8 >= rVar2.f2414e ? Math.pow((d10 * d8) + d11, rVar2.f2410a) + rVar2.f2415f : (d12 * d8) + rVar2.f2416g;
                        case 4:
                            float[] fArr4 = d.f2362a;
                            return d.b(rVar2, d8);
                        case 5:
                            float[] fArr5 = d.f2362a;
                            return d.d(rVar2, d8);
                        case 6:
                            double d13 = rVar2.f2411b;
                            double d14 = rVar2.f2412c;
                            double d15 = rVar2.f2413d;
                            return d8 >= rVar2.f2414e * d15 ? (Math.pow(d8, 1.0d / rVar2.f2410a) - d14) / d13 : d8 / d15;
                        default:
                            double d16 = rVar2.f2411b;
                            double d17 = rVar2.f2412c;
                            double d18 = rVar2.f2413d;
                            return d8 >= rVar2.f2414e * d18 ? (Math.pow(d8 - rVar2.f2415f, 1.0d / rVar2.f2410a) - d17) / d16 : (d8 - rVar2.f2416g) / d18;
                    }
                }
            };
        } else if (d5 == -2.0d) {
            final int i10 = 1;
            iVar2 = new i() { // from class: o0.o
                @Override // o0.i
                public final double a(double d8) {
                    int i62 = i10;
                    r rVar2 = rVar;
                    switch (i62) {
                        case 0:
                            float[] fArr2 = d.f2362a;
                            return d.a(rVar2, d8);
                        case 1:
                            float[] fArr3 = d.f2362a;
                            return d.c(rVar2, d8);
                        case 2:
                            double d9 = rVar2.f2411b;
                            return d8 >= rVar2.f2414e ? Math.pow((d9 * d8) + rVar2.f2412c, rVar2.f2410a) : d8 * rVar2.f2413d;
                        case 3:
                            double d10 = rVar2.f2411b;
                            double d11 = rVar2.f2412c;
                            double d12 = rVar2.f2413d;
                            return d8 >= rVar2.f2414e ? Math.pow((d10 * d8) + d11, rVar2.f2410a) + rVar2.f2415f : (d12 * d8) + rVar2.f2416g;
                        case 4:
                            float[] fArr4 = d.f2362a;
                            return d.b(rVar2, d8);
                        case 5:
                            float[] fArr5 = d.f2362a;
                            return d.d(rVar2, d8);
                        case 6:
                            double d13 = rVar2.f2411b;
                            double d14 = rVar2.f2412c;
                            double d15 = rVar2.f2413d;
                            return d8 >= rVar2.f2414e * d15 ? (Math.pow(d8, 1.0d / rVar2.f2410a) - d14) / d13 : d8 / d15;
                        default:
                            double d16 = rVar2.f2411b;
                            double d17 = rVar2.f2412c;
                            double d18 = rVar2.f2413d;
                            return d8 >= rVar2.f2414e * d18 ? (Math.pow(d8 - rVar2.f2415f, 1.0d / rVar2.f2410a) - d17) / d16 : (d8 - rVar2.f2416g) / d18;
                    }
                }
            };
        } else if (d7 == 0.0d && d6 == 0.0d) {
            final int i11 = 2;
            iVar2 = new i() { // from class: o0.o
                @Override // o0.i
                public final double a(double d8) {
                    int i62 = i11;
                    r rVar2 = rVar;
                    switch (i62) {
                        case 0:
                            float[] fArr2 = d.f2362a;
                            return d.a(rVar2, d8);
                        case 1:
                            float[] fArr3 = d.f2362a;
                            return d.c(rVar2, d8);
                        case 2:
                            double d9 = rVar2.f2411b;
                            return d8 >= rVar2.f2414e ? Math.pow((d9 * d8) + rVar2.f2412c, rVar2.f2410a) : d8 * rVar2.f2413d;
                        case 3:
                            double d10 = rVar2.f2411b;
                            double d11 = rVar2.f2412c;
                            double d12 = rVar2.f2413d;
                            return d8 >= rVar2.f2414e ? Math.pow((d10 * d8) + d11, rVar2.f2410a) + rVar2.f2415f : (d12 * d8) + rVar2.f2416g;
                        case 4:
                            float[] fArr4 = d.f2362a;
                            return d.b(rVar2, d8);
                        case 5:
                            float[] fArr5 = d.f2362a;
                            return d.d(rVar2, d8);
                        case 6:
                            double d13 = rVar2.f2411b;
                            double d14 = rVar2.f2412c;
                            double d15 = rVar2.f2413d;
                            return d8 >= rVar2.f2414e * d15 ? (Math.pow(d8, 1.0d / rVar2.f2410a) - d14) / d13 : d8 / d15;
                        default:
                            double d16 = rVar2.f2411b;
                            double d17 = rVar2.f2412c;
                            double d18 = rVar2.f2413d;
                            return d8 >= rVar2.f2414e * d18 ? (Math.pow(d8 - rVar2.f2415f, 1.0d / rVar2.f2410a) - d17) / d16 : (d8 - rVar2.f2416g) / d18;
                    }
                }
            };
        } else {
            final int i12 = 3;
            iVar2 = new i() { // from class: o0.o
                @Override // o0.i
                public final double a(double d8) {
                    int i62 = i12;
                    r rVar2 = rVar;
                    switch (i62) {
                        case 0:
                            float[] fArr2 = d.f2362a;
                            return d.a(rVar2, d8);
                        case 1:
                            float[] fArr3 = d.f2362a;
                            return d.c(rVar2, d8);
                        case 2:
                            double d9 = rVar2.f2411b;
                            return d8 >= rVar2.f2414e ? Math.pow((d9 * d8) + rVar2.f2412c, rVar2.f2410a) : d8 * rVar2.f2413d;
                        case 3:
                            double d10 = rVar2.f2411b;
                            double d11 = rVar2.f2412c;
                            double d12 = rVar2.f2413d;
                            return d8 >= rVar2.f2414e ? Math.pow((d10 * d8) + d11, rVar2.f2410a) + rVar2.f2415f : (d12 * d8) + rVar2.f2416g;
                        case 4:
                            float[] fArr4 = d.f2362a;
                            return d.b(rVar2, d8);
                        case 5:
                            float[] fArr5 = d.f2362a;
                            return d.d(rVar2, d8);
                        case 6:
                            double d13 = rVar2.f2411b;
                            double d14 = rVar2.f2412c;
                            double d15 = rVar2.f2413d;
                            return d8 >= rVar2.f2414e * d15 ? (Math.pow(d8, 1.0d / rVar2.f2410a) - d14) / d13 : d8 / d15;
                        default:
                            double d16 = rVar2.f2411b;
                            double d17 = rVar2.f2412c;
                            double d18 = rVar2.f2413d;
                            return d8 >= rVar2.f2414e * d18 ? (Math.pow(d8 - rVar2.f2415f, 1.0d / rVar2.f2410a) - d17) / d16 : (d8 - rVar2.f2416g) / d18;
                    }
                }
            };
        }
        this(str, fArr, sVar, null, iVar, iVar2, 0.0f, 1.0f, rVar, i4);
    }

    @Override // o0.c
    public final float a(int i4) {
        return this.f2400f;
    }

    @Override // o0.c
    public final float b(int i4) {
        return this.f2399e;
    }

    @Override // o0.c
    public final boolean c() {
        return this.f2409o;
    }

    @Override // o0.c
    public final long d(float f4, float f5, float f6) {
        double d5 = f4;
        m mVar = this.f2408n;
        float fA = (float) mVar.a(d5);
        float fA2 = (float) mVar.a(f5);
        float fA3 = (float) mVar.a(f6);
        float[] fArr = this.f2403i;
        if (fArr.length < 9) {
            return 0L;
        }
        float f7 = (fArr[6] * fA3) + (fArr[3] * fA2) + (fArr[0] * fA);
        float f8 = (fArr[7] * fA3) + (fArr[4] * fA2) + (fArr[1] * fA);
        return (Float.floatToRawIntBits(f8) & 4294967295L) | (Float.floatToRawIntBits(f7) << 32);
    }

    @Override // o0.c
    public final float e(float f4, float f5, float f6) {
        double d5 = f4;
        m mVar = this.f2408n;
        float fA = (float) mVar.a(d5);
        float fA2 = (float) mVar.a(f5);
        float fA3 = (float) mVar.a(f6);
        float[] fArr = this.f2403i;
        return (fArr[8] * fA3) + (fArr[5] * fA2) + (fArr[2] * fA);
    }

    @Override // o0.c
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        q qVar = (q) obj;
        r rVar = qVar.f2401g;
        if (Float.compare(qVar.f2399e, this.f2399e) != 0 || Float.compare(qVar.f2400f, this.f2400f) != 0 || !p3.g.a(this.f2398d, qVar.f2398d) || !Arrays.equals(this.f2402h, qVar.f2402h)) {
            return false;
        }
        r rVar2 = this.f2401g;
        if (rVar2 != null) {
            return p3.g.a(rVar2, rVar);
        }
        if (rVar == null) {
            return true;
        }
        if (p3.g.a(this.f2405k, qVar.f2405k)) {
            return p3.g.a(this.f2407m, qVar.f2407m);
        }
        return false;
    }

    @Override // o0.c
    public final long f(float f4, float f5, float f6, float f7, c cVar) {
        float[] fArr = this.f2404j;
        float f8 = (fArr[6] * f6) + (fArr[3] * f5) + (fArr[0] * f4);
        float f9 = (fArr[7] * f6) + (fArr[4] * f5) + (fArr[1] * f4);
        float f10 = (fArr[8] * f6) + (fArr[5] * f5) + (fArr[2] * f4);
        m mVar = this.f2406l;
        return v.a((float) mVar.a(f8), (float) mVar.a(f9), (float) mVar.a(f10), f7, cVar);
    }

    @Override // o0.c
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.f2402h) + ((this.f2398d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f4 = this.f2399e;
        int iFloatToIntBits = (iHashCode + (f4 == 0.0f ? 0 : Float.floatToIntBits(f4))) * 31;
        float f5 = this.f2400f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f5 == 0.0f ? 0 : Float.floatToIntBits(f5))) * 31;
        r rVar = this.f2401g;
        int iHashCode2 = iFloatToIntBits2 + (rVar != null ? rVar.hashCode() : 0);
        if (rVar == null) {
            return this.f2407m.hashCode() + ((this.f2405k.hashCode() + (iHashCode2 * 31)) * 31);
        }
        return iHashCode2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x025f A[EDGE_INSN: B:68:0x025f->B:69:0x0261 BREAK  A[LOOP:1: B:61:0x0227->B:67:0x0258], EDGE_INSN: B:75:0x025f->B:68:0x025f BREAK  A[LOOP:0: B:46:0x01f0->B:52:0x020d]] */
    /* JADX WARN: Type inference failed for: r41v1 */
    /* JADX WARN: Type inference failed for: r41v2 */
    /* JADX WARN: Type inference failed for: r41v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public q(java.lang.String r33, float[] r34, o0.s r35, float[] r36, o0.i r37, o0.i r38, float r39, float r40, o0.r r41, int r42) {
        /*
            Method dump skipped, instructions count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.q.<init>(java.lang.String, float[], o0.s, float[], o0.i, o0.i, float, float, o0.r, int):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public q(String str, float[] fArr, s sVar, final double d5, float f4, float f5, int i4) {
        i iVar;
        i iVar2 = f2397p;
        if (d5 == 1.0d) {
            iVar = iVar2;
        } else {
            final int i5 = 0;
            iVar = new i() { // from class: o0.n
                @Override // o0.i
                public final double a(double d6) {
                    switch (i5) {
                        case 0:
                            if (d6 < 0.0d) {
                                d6 = 0.0d;
                            }
                            return Math.pow(d6, 1.0d / d5);
                        default:
                            if (d6 < 0.0d) {
                                d6 = 0.0d;
                            }
                            return Math.pow(d6, d5);
                    }
                }
            };
        }
        if (d5 != 1.0d) {
            final int i6 = 1;
            iVar2 = new i() { // from class: o0.n
                @Override // o0.i
                public final double a(double d6) {
                    switch (i6) {
                        case 0:
                            if (d6 < 0.0d) {
                                d6 = 0.0d;
                            }
                            return Math.pow(d6, 1.0d / d5);
                        default:
                            if (d6 < 0.0d) {
                                d6 = 0.0d;
                            }
                            return Math.pow(d6, d5);
                    }
                }
            };
        }
        this(str, fArr, sVar, null, iVar, iVar2, f4, f5, new r(d5, 1.0d, 0.0d, 0.0d, 0.0d), i4);
    }
}
