package i;

import java.util.Arrays;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public int[] f1587a;

    /* renamed from: b, reason: collision with root package name */
    public int f1588b;

    public u(int i4) {
        this.f1587a = i4 == 0 ? n.f1553a : new int[i4];
    }

    public final void a(int i4) {
        int i5 = this.f1588b + 1;
        int[] iArr = this.f1587a;
        if (iArr.length < i5) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(i5, (iArr.length * 3) / 2));
            p3.g.d(iArrCopyOf, "copyOf(...)");
            this.f1587a = iArrCopyOf;
        }
        int[] iArr2 = this.f1587a;
        int i6 = this.f1588b;
        iArr2[i6] = i4;
        this.f1588b = i6 + 1;
    }

    public final int b(int i4) {
        if (i4 >= 0 && i4 < this.f1588b) {
            return this.f1587a[i4];
        }
        j.a.d("Index must be between 0 and size");
        throw null;
    }

    public final void c(int i4) {
        int i5;
        if (i4 < 0 || i4 >= (i5 = this.f1588b)) {
            j.a.d("Index must be between 0 and size");
            throw null;
        }
        int[] iArr = this.f1587a;
        int i6 = iArr[i4];
        if (i4 != i5 - 1) {
            e3.l.N(iArr, iArr, i4, i4 + 1, i5);
        }
        this.f1588b--;
    }

    public final void d(int i4, int i5) {
        if (i4 < 0 || i4 >= this.f1588b) {
            j.a.d("Index must be between 0 and size");
            throw null;
        }
        int[] iArr = this.f1587a;
        int i6 = iArr[i4];
        iArr[i4] = i5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u) {
            u uVar = (u) obj;
            int i4 = uVar.f1588b;
            int i5 = this.f1588b;
            if (i4 == i5) {
                int[] iArr = this.f1587a;
                int[] iArr2 = uVar.f1587a;
                s3.d dVarA = o.d.A(0, i5);
                int i6 = dVarA.f2871d;
                int i7 = dVarA.f2872e;
                if (i6 > i7) {
                    return true;
                }
                while (iArr[i6] == iArr2[i6]) {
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
        int[] iArr = this.f1587a;
        int i4 = this.f1588b;
        int iHashCode = 0;
        for (int i5 = 0; i5 < i4; i5++) {
            iHashCode += Integer.hashCode(iArr[i5]) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        int[] iArr = this.f1587a;
        int i4 = this.f1588b;
        int i5 = 0;
        while (true) {
            if (i5 >= i4) {
                sb.append((CharSequence) "]");
                break;
            }
            int i6 = iArr[i5];
            if (i5 == -1) {
                sb.append((CharSequence) "...");
                break;
            }
            if (i5 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append(i6);
            i5++;
        }
        String string = sb.toString();
        p3.g.d(string, "toString(...)");
        return string;
    }

    public /* synthetic */ u() {
        this(16);
    }
}
