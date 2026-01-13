package i;

import java.util.Arrays;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class p0 implements Cloneable {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ int[] f1563d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object[] f1564e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ int f1565f;

    public p0() {
        int i4;
        int i5 = 4;
        while (true) {
            i4 = 40;
            if (i5 >= 32) {
                break;
            }
            int i6 = (1 << i5) - 12;
            if (40 <= i6) {
                i4 = i6;
                break;
            }
            i5++;
        }
        int i7 = i4 / 4;
        this.f1563d = new int[i7];
        this.f1564e = new Object[i7];
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final p0 clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        p3.g.c(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        p0 p0Var = (p0) objClone;
        p0Var.f1563d = (int[]) this.f1563d.clone();
        p0Var.f1564e = (Object[]) this.f1564e.clone();
        return p0Var;
    }

    public final Object b(int i4) {
        Object obj;
        int iA = j.a.a(this.f1563d, this.f1565f, i4);
        if (iA < 0 || (obj = this.f1564e[iA]) == q.f1568c) {
            return null;
        }
        return obj;
    }

    public final void c(int i4, Object obj) {
        int iA = j.a.a(this.f1563d, this.f1565f, i4);
        if (iA >= 0) {
            this.f1564e[iA] = obj;
            return;
        }
        int i5 = ~iA;
        int i6 = this.f1565f;
        if (i5 < i6) {
            Object[] objArr = this.f1564e;
            if (objArr[i5] == q.f1568c) {
                this.f1563d[i5] = i4;
                objArr[i5] = obj;
                return;
            }
        }
        if (i6 >= this.f1563d.length) {
            int i7 = (i6 + 1) * 4;
            int i8 = 4;
            while (true) {
                if (i8 >= 32) {
                    break;
                }
                int i9 = (1 << i8) - 12;
                if (i7 <= i9) {
                    i7 = i9;
                    break;
                }
                i8++;
            }
            int i10 = i7 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.f1563d, i10);
            p3.g.d(iArrCopyOf, "copyOf(...)");
            this.f1563d = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f1564e, i10);
            p3.g.d(objArrCopyOf, "copyOf(...)");
            this.f1564e = objArrCopyOf;
        }
        int i11 = this.f1565f;
        if (i11 - i5 != 0) {
            int[] iArr = this.f1563d;
            int i12 = i5 + 1;
            e3.l.N(iArr, iArr, i12, i5, i11);
            Object[] objArr2 = this.f1564e;
            e3.l.P(objArr2, objArr2, i12, i5, this.f1565f);
        }
        this.f1563d[i5] = i4;
        this.f1564e[i5] = obj;
        this.f1565f++;
    }

    public final Object d(int i4) {
        Object[] objArr = this.f1564e;
        if (i4 < objArr.length) {
            return objArr[i4];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final String toString() {
        int i4 = this.f1565f;
        if (i4 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i4 * 28);
        sb.append('{');
        int i5 = this.f1565f;
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            sb.append(this.f1563d[i6]);
            sb.append('=');
            Object objD = d(i6);
            if (objD != this) {
                sb.append(objD);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        p3.g.d(string, "toString(...)");
        return string;
    }
}
