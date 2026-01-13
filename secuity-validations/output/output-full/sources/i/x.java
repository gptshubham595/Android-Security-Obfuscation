package i;

import java.util.Arrays;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public long[] f1595a;

    /* renamed from: b, reason: collision with root package name */
    public int f1596b;

    public x(int i4) {
        this.f1595a = i4 == 0 ? o.f1555a : new long[i4];
    }

    public final void a(long j4) {
        int i4 = this.f1596b + 1;
        long[] jArr = this.f1595a;
        if (jArr.length < i4) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i4, (jArr.length * 3) / 2));
            p3.g.d(jArrCopyOf, "copyOf(...)");
            this.f1595a = jArrCopyOf;
        }
        long[] jArr2 = this.f1595a;
        int i5 = this.f1596b;
        jArr2[i5] = j4;
        this.f1596b = i5 + 1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x) {
            x xVar = (x) obj;
            int i4 = xVar.f1596b;
            int i5 = this.f1596b;
            if (i4 == i5) {
                long[] jArr = this.f1595a;
                long[] jArr2 = xVar.f1595a;
                s3.d dVarA = o.d.A(0, i5);
                int i6 = dVarA.f2871d;
                int i7 = dVarA.f2872e;
                if (i6 > i7) {
                    return true;
                }
                while (jArr[i6] == jArr2[i6]) {
                    if (i6 == i7) {
                        return true;
                    }
                    i6++;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        long[] jArr = this.f1595a;
        int i4 = this.f1596b;
        int iHashCode = 0;
        for (int i5 = 0; i5 < i4; i5++) {
            iHashCode += Long.hashCode(jArr[i5]) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        long[] jArr = this.f1595a;
        int i4 = this.f1596b;
        int i5 = 0;
        while (true) {
            if (i5 >= i4) {
                sb.append((CharSequence) "]");
                break;
            }
            long j4 = jArr[i5];
            if (i5 == -1) {
                sb.append((CharSequence) "...");
                break;
            }
            if (i5 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append(j4);
            i5++;
        }
        String string = sb.toString();
        p3.g.d(string, "toString(...)");
        return string;
    }
}
