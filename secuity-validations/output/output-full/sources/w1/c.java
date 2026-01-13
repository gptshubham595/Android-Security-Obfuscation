package w1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public interface c {
    default long C(float f4) {
        return s(J(f4));
    }

    default float G(int i4) {
        return i4 / l();
    }

    default float I(long j4) {
        float fC;
        float fI;
        if (!l.a(k.b(j4), 4294967296L)) {
            g.b("Only Sp can convert to Px");
        }
        float[] fArr = x1.b.f3746a;
        if (i() >= 1.03f) {
            x1.a aVarA = x1.b.a(i());
            fC = k.c(j4);
            if (aVarA != null) {
                return aVarA.b(fC);
            }
            fI = i();
        } else {
            fC = k.c(j4);
            fI = i();
        }
        return fI * fC;
    }

    default float J(float f4) {
        return f4 / l();
    }

    default int d(float f4) {
        float fU = u(f4);
        if (Float.isInfinite(fU)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fU);
    }

    float i();

    float l();

    default long r(long j4) {
        if (j4 == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        float fU = u(Float.intBitsToFloat((int) (j4 >> 32)));
        float fU2 = u(Float.intBitsToFloat((int) (j4 & 4294967295L)));
        return (Float.floatToRawIntBits(fU2) & 4294967295L) | (Float.floatToRawIntBits(fU) << 32);
    }

    default long s(float f4) {
        float[] fArr = x1.b.f3746a;
        if (i() < 1.03f) {
            return o.d.t(4294967296L, f4 / i());
        }
        x1.a aVarA = x1.b.a(i());
        return o.d.t(4294967296L, aVarA != null ? aVarA.a(f4) : f4 / i());
    }

    default float u(float f4) {
        return l() * f4;
    }

    default float v(long j4) {
        if (!l.a(k.b(j4), 4294967296L)) {
            g.b("Only Sp can convert to Px");
        }
        return u(I(j4));
    }
}
