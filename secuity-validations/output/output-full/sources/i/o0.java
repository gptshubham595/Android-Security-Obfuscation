package i;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class o0 {

    /* renamed from: d, reason: collision with root package name */
    public int[] f1556d = j.a.f1761a;

    /* renamed from: e, reason: collision with root package name */
    public Object[] f1557e = j.a.f1763c;

    /* renamed from: f, reason: collision with root package name */
    public int f1558f;

    public final int a(Object obj) {
        int i4 = this.f1558f * 2;
        Object[] objArr = this.f1557e;
        if (obj == null) {
            for (int i5 = 1; i5 < i4; i5 += 2) {
                if (objArr[i5] == null) {
                    return i5 >> 1;
                }
            }
            return -1;
        }
        for (int i6 = 1; i6 < i4; i6 += 2) {
            if (obj.equals(objArr[i6])) {
                return i6 >> 1;
            }
        }
        return -1;
    }

    public final int b(int i4, Object obj) {
        int i5 = this.f1558f;
        if (i5 == 0) {
            return -1;
        }
        int iA = j.a.a(this.f1556d, i5, i4);
        if (iA < 0 || p3.g.a(obj, this.f1557e[iA << 1])) {
            return iA;
        }
        int i6 = iA + 1;
        while (i6 < i5 && this.f1556d[i6] == i4) {
            if (p3.g.a(obj, this.f1557e[i6 << 1])) {
                return i6;
            }
            i6++;
        }
        for (int i7 = iA - 1; i7 >= 0 && this.f1556d[i7] == i4; i7--) {
            if (p3.g.a(obj, this.f1557e[i7 << 1])) {
                return i7;
            }
        }
        return ~i6;
    }

    public final int c(Object obj) {
        return obj == null ? d() : b(obj.hashCode(), obj);
    }

    public final void clear() {
        if (this.f1558f > 0) {
            this.f1556d = j.a.f1761a;
            this.f1557e = j.a.f1763c;
            this.f1558f = 0;
        }
        if (this.f1558f > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return c(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public final int d() {
        int i4 = this.f1558f;
        if (i4 == 0) {
            return -1;
        }
        int iA = j.a.a(this.f1556d, i4, 0);
        if (iA < 0 || this.f1557e[iA << 1] == null) {
            return iA;
        }
        int i5 = iA + 1;
        while (i5 < i4 && this.f1556d[i5] == 0) {
            if (this.f1557e[i5 << 1] == null) {
                return i5;
            }
            i5++;
        }
        for (int i6 = iA - 1; i6 >= 0 && this.f1556d[i6] == 0; i6--) {
            if (this.f1557e[i6 << 1] == null) {
                return i6;
            }
        }
        return ~i5;
    }

    public final Object e(int i4) {
        boolean z4 = false;
        if (i4 >= 0 && i4 < this.f1558f) {
            z4 = true;
        }
        if (z4) {
            return this.f1557e[i4 << 1];
        }
        j.a.c("Expected index to be within 0..size()-1, but was " + i4);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof o0) {
                int i4 = this.f1558f;
                if (i4 != ((o0) obj).f1558f) {
                    return false;
                }
                o0 o0Var = (o0) obj;
                for (int i5 = 0; i5 < i4; i5++) {
                    Object objE = e(i5);
                    Object objH = h(i5);
                    Object obj2 = o0Var.get(objE);
                    if (objH == null) {
                        if (obj2 != null || !o0Var.containsKey(objE)) {
                            return false;
                        }
                    } else if (!objH.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f1558f != ((Map) obj).size()) {
                return false;
            }
            int i6 = this.f1558f;
            for (int i7 = 0; i7 < i6; i7++) {
                Object objE2 = e(i7);
                Object objH2 = h(i7);
                Object obj3 = ((Map) obj).get(objE2);
                if (objH2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objE2)) {
                        return false;
                    }
                } else if (!objH2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i4) {
        int i5;
        if (i4 < 0 || i4 >= (i5 = this.f1558f)) {
            j.a.c("Expected index to be within 0..size()-1, but was " + i4);
            throw null;
        }
        Object[] objArr = this.f1557e;
        int i6 = i4 << 1;
        Object obj = objArr[i6 + 1];
        if (i5 <= 1) {
            clear();
            return obj;
        }
        int i7 = i5 - 1;
        int[] iArr = this.f1556d;
        if (iArr.length <= 8 || i5 >= iArr.length / 3) {
            if (i4 < i7) {
                int i8 = i4 + 1;
                e3.l.N(iArr, iArr, i4, i8, i5);
                Object[] objArr2 = this.f1557e;
                e3.l.P(objArr2, objArr2, i6, i8 << 1, i5 << 1);
            }
            Object[] objArr3 = this.f1557e;
            int i9 = i7 << 1;
            objArr3[i9] = null;
            objArr3[i9 + 1] = null;
        } else {
            int i10 = i5 > 8 ? i5 + (i5 >> 1) : 8;
            int[] iArrCopyOf = Arrays.copyOf(iArr, i10);
            p3.g.d(iArrCopyOf, "copyOf(...)");
            this.f1556d = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f1557e, i10 << 1);
            p3.g.d(objArrCopyOf, "copyOf(...)");
            this.f1557e = objArrCopyOf;
            if (i5 != this.f1558f) {
                throw new ConcurrentModificationException();
            }
            if (i4 > 0) {
                e3.l.N(iArr, this.f1556d, 0, 0, i4);
                e3.l.P(objArr, this.f1557e, 0, 0, i6);
            }
            if (i4 < i7) {
                int i11 = i4 + 1;
                e3.l.N(iArr, this.f1556d, i4, i11, i5);
                e3.l.P(objArr, this.f1557e, i6, i11 << 1, i5 << 1);
            }
        }
        if (i5 != this.f1558f) {
            throw new ConcurrentModificationException();
        }
        this.f1558f = i7;
        return obj;
    }

    public final Object g(int i4, Object obj) {
        boolean z4 = false;
        if (i4 >= 0 && i4 < this.f1558f) {
            z4 = true;
        }
        if (!z4) {
            j.a.c("Expected index to be within 0..size()-1, but was " + i4);
            throw null;
        }
        int i5 = (i4 << 1) + 1;
        Object[] objArr = this.f1557e;
        Object obj2 = objArr[i5];
        objArr[i5] = obj;
        return obj2;
    }

    public Object get(Object obj) {
        int iC = c(obj);
        if (iC >= 0) {
            return this.f1557e[(iC << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iC = c(obj);
        return iC >= 0 ? this.f1557e[(iC << 1) + 1] : obj2;
    }

    public final Object h(int i4) {
        boolean z4 = false;
        if (i4 >= 0 && i4 < this.f1558f) {
            z4 = true;
        }
        if (z4) {
            return this.f1557e[(i4 << 1) + 1];
        }
        j.a.c("Expected index to be within 0..size()-1, but was " + i4);
        throw null;
    }

    public final int hashCode() {
        int[] iArr = this.f1556d;
        Object[] objArr = this.f1557e;
        int i4 = this.f1558f;
        int i5 = 1;
        int i6 = 0;
        int iHashCode = 0;
        while (i6 < i4) {
            Object obj = objArr[i5];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i6];
            i6++;
            i5 += 2;
        }
        return iHashCode;
    }

    public final boolean isEmpty() {
        return this.f1558f <= 0;
    }

    public final Object put(Object obj, Object obj2) {
        int i4 = this.f1558f;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iB = obj != null ? b(iHashCode, obj) : d();
        if (iB >= 0) {
            int i5 = (iB << 1) + 1;
            Object[] objArr = this.f1557e;
            Object obj3 = objArr[i5];
            objArr[i5] = obj2;
            return obj3;
        }
        int i6 = ~iB;
        int[] iArr = this.f1556d;
        if (i4 >= iArr.length) {
            int i7 = 8;
            if (i4 >= 8) {
                i7 = (i4 >> 1) + i4;
            } else if (i4 < 4) {
                i7 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i7);
            p3.g.d(iArrCopyOf, "copyOf(...)");
            this.f1556d = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f1557e, i7 << 1);
            p3.g.d(objArrCopyOf, "copyOf(...)");
            this.f1557e = objArrCopyOf;
            if (i4 != this.f1558f) {
                throw new ConcurrentModificationException();
            }
        }
        if (i6 < i4) {
            int[] iArr2 = this.f1556d;
            int i8 = i6 + 1;
            e3.l.N(iArr2, iArr2, i8, i6, i4);
            Object[] objArr2 = this.f1557e;
            e3.l.P(objArr2, objArr2, i8 << 1, i6 << 1, this.f1558f << 1);
        }
        int i9 = this.f1558f;
        if (i4 == i9) {
            int[] iArr3 = this.f1556d;
            if (i6 < iArr3.length) {
                iArr3[i6] = iHashCode;
                Object[] objArr3 = this.f1557e;
                int i10 = i6 << 1;
                objArr3[i10] = obj;
                objArr3[i10 + 1] = obj2;
                this.f1558f = i9 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int iC = c(obj);
        if (iC >= 0) {
            return f(iC);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iC = c(obj);
        if (iC >= 0) {
            return g(iC, obj2);
        }
        return null;
    }

    public final int size() {
        return this.f1558f;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f1558f * 28);
        sb.append('{');
        int i4 = this.f1558f;
        for (int i5 = 0; i5 < i4; i5++) {
            if (i5 > 0) {
                sb.append(", ");
            }
            Object objE = e(i5);
            if (objE != sb) {
                sb.append(objE);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objH = h(i5);
            if (objH != sb) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        p3.g.d(string, "toString(...)");
        return string;
    }

    public final boolean remove(Object obj, Object obj2) {
        int iC = c(obj);
        if (iC < 0 || !p3.g.a(obj2, h(iC))) {
            return false;
        }
        f(iC);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iC = c(obj);
        if (iC < 0 || !p3.g.a(obj2, h(iC))) {
            return false;
        }
        g(iC, obj3);
        return true;
    }
}
