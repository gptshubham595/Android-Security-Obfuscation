package i;

import java.util.Arrays;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class p implements Cloneable {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ boolean f1559d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ long[] f1560e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object[] f1561f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ int f1562g;

    public p(int i4) {
        if (i4 == 0) {
            this.f1560e = j.a.f1762b;
            this.f1561f = j.a.f1763c;
            return;
        }
        int i5 = i4 * 8;
        int i6 = 4;
        while (true) {
            if (i6 >= 32) {
                break;
            }
            int i7 = (1 << i6) - 12;
            if (i5 <= i7) {
                i5 = i7;
                break;
            }
            i6++;
        }
        int i8 = i5 / 8;
        this.f1560e = new long[i8];
        this.f1561f = new Object[i8];
    }

    public final long a(int i4) {
        int i5;
        if (i4 < 0 || i4 >= (i5 = this.f1562g)) {
            j.a.c("Expected index to be within 0..size()-1, but was " + i4);
            throw null;
        }
        if (this.f1559d) {
            long[] jArr = this.f1560e;
            Object[] objArr = this.f1561f;
            int i6 = 0;
            for (int i7 = 0; i7 < i5; i7++) {
                Object obj = objArr[i7];
                if (obj != q.f1566a) {
                    if (i7 != i6) {
                        jArr[i6] = jArr[i7];
                        objArr[i6] = obj;
                        objArr[i7] = null;
                    }
                    i6++;
                }
            }
            this.f1559d = false;
            this.f1562g = i6;
        }
        return this.f1560e[i4];
    }

    public final void b(long j4, Object obj) {
        Object obj2 = q.f1566a;
        int iB = j.a.b(this.f1560e, this.f1562g, j4);
        if (iB >= 0) {
            this.f1561f[iB] = obj;
            return;
        }
        int i4 = ~iB;
        int i5 = this.f1562g;
        if (i4 < i5) {
            Object[] objArr = this.f1561f;
            if (objArr[i4] == obj2) {
                this.f1560e[i4] = j4;
                objArr[i4] = obj;
                return;
            }
        }
        if (this.f1559d) {
            long[] jArr = this.f1560e;
            if (i5 >= jArr.length) {
                Object[] objArr2 = this.f1561f;
                int i6 = 0;
                for (int i7 = 0; i7 < i5; i7++) {
                    Object obj3 = objArr2[i7];
                    if (obj3 != obj2) {
                        if (i7 != i6) {
                            jArr[i6] = jArr[i7];
                            objArr2[i6] = obj3;
                            objArr2[i7] = null;
                        }
                        i6++;
                    }
                }
                this.f1559d = false;
                this.f1562g = i6;
                i4 = ~j.a.b(this.f1560e, i6, j4);
            }
        }
        int i8 = this.f1562g;
        if (i8 >= this.f1560e.length) {
            int i9 = (i8 + 1) * 8;
            int i10 = 4;
            while (true) {
                if (i10 >= 32) {
                    break;
                }
                int i11 = (1 << i10) - 12;
                if (i9 <= i11) {
                    i9 = i11;
                    break;
                }
                i10++;
            }
            int i12 = i9 / 8;
            long[] jArrCopyOf = Arrays.copyOf(this.f1560e, i12);
            p3.g.d(jArrCopyOf, "copyOf(...)");
            this.f1560e = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f1561f, i12);
            p3.g.d(objArrCopyOf, "copyOf(...)");
            this.f1561f = objArrCopyOf;
        }
        int i13 = this.f1562g;
        if (i13 - i4 != 0) {
            long[] jArr2 = this.f1560e;
            int i14 = i4 + 1;
            e3.l.O(jArr2, jArr2, i14, i4, i13);
            Object[] objArr3 = this.f1561f;
            e3.l.P(objArr3, objArr3, i14, i4, this.f1562g);
        }
        this.f1560e[i4] = j4;
        this.f1561f[i4] = obj;
        this.f1562g++;
    }

    public final int c() {
        if (this.f1559d) {
            int i4 = this.f1562g;
            long[] jArr = this.f1560e;
            Object[] objArr = this.f1561f;
            int i5 = 0;
            for (int i6 = 0; i6 < i4; i6++) {
                Object obj = objArr[i6];
                if (obj != q.f1566a) {
                    if (i6 != i5) {
                        jArr[i5] = jArr[i6];
                        objArr[i5] = obj;
                        objArr[i6] = null;
                    }
                    i5++;
                }
            }
            this.f1559d = false;
            this.f1562g = i5;
        }
        return this.f1562g;
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        p3.g.c(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        p pVar = (p) objClone;
        pVar.f1560e = (long[]) this.f1560e.clone();
        pVar.f1561f = (Object[]) this.f1561f.clone();
        return pVar;
    }

    public final Object d(int i4) {
        int i5;
        if (i4 < 0 || i4 >= (i5 = this.f1562g)) {
            j.a.c("Expected index to be within 0..size()-1, but was " + i4);
            throw null;
        }
        if (this.f1559d) {
            long[] jArr = this.f1560e;
            Object[] objArr = this.f1561f;
            int i6 = 0;
            for (int i7 = 0; i7 < i5; i7++) {
                Object obj = objArr[i7];
                if (obj != q.f1566a) {
                    if (i7 != i6) {
                        jArr[i6] = jArr[i7];
                        objArr[i6] = obj;
                        objArr[i7] = null;
                    }
                    i6++;
                }
            }
            this.f1559d = false;
            this.f1562g = i6;
        }
        return this.f1561f[i4];
    }

    public final String toString() {
        if (c() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f1562g * 28);
        sb.append('{');
        int i4 = this.f1562g;
        for (int i5 = 0; i5 < i4; i5++) {
            if (i5 > 0) {
                sb.append(", ");
            }
            sb.append(a(i5));
            sb.append('=');
            Object objD = d(i5);
            if (objD != sb) {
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
