package i;

import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f1470a;

    /* renamed from: b, reason: collision with root package name */
    public int f1471b;

    public b0(int i4) {
        this.f1470a = i4 == 0 ? k0.f1543a : new Object[i4];
    }

    public final void a(Object obj) {
        int i4 = this.f1471b + 1;
        Object[] objArr = this.f1470a;
        if (objArr.length < i4) {
            l(i4, objArr);
        }
        Object[] objArr2 = this.f1470a;
        int i5 = this.f1471b;
        objArr2[i5] = obj;
        this.f1471b = i5 + 1;
    }

    public final void b(List list) {
        if (list.isEmpty()) {
            return;
        }
        int i4 = this.f1471b;
        int size = list.size() + i4;
        Object[] objArr = this.f1470a;
        if (objArr.length < size) {
            l(size, objArr);
        }
        Object[] objArr2 = this.f1470a;
        int size2 = list.size();
        for (int i5 = 0; i5 < size2; i5++) {
            objArr2[i5 + i4] = list.get(i5);
        }
        this.f1471b = list.size() + this.f1471b;
    }

    public final void c() {
        e3.l.T(this.f1470a, 0, this.f1471b);
        this.f1471b = 0;
    }

    public final Object d() {
        if (!g()) {
            return this.f1470a[0];
        }
        j.a.e("ObjectList is empty.");
        throw null;
    }

    public final Object e(int i4) {
        if (i4 >= 0 && i4 < this.f1471b) {
            return this.f1470a[i4];
        }
        m(i4);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b0) {
            b0 b0Var = (b0) obj;
            int i4 = b0Var.f1471b;
            int i5 = this.f1471b;
            if (i4 == i5) {
                Object[] objArr = this.f1470a;
                Object[] objArr2 = b0Var.f1470a;
                s3.d dVarA = o.d.A(0, i5);
                int i6 = dVarA.f2871d;
                int i7 = dVarA.f2872e;
                if (i6 > i7) {
                    return true;
                }
                while (p3.g.a(objArr[i6], objArr2[i6])) {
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

    public final int f(Object obj) {
        int i4 = 0;
        if (obj == null) {
            Object[] objArr = this.f1470a;
            int i5 = this.f1471b;
            while (i4 < i5) {
                if (objArr[i4] == null) {
                    return i4;
                }
                i4++;
            }
            return -1;
        }
        Object[] objArr2 = this.f1470a;
        int i6 = this.f1471b;
        while (i4 < i6) {
            if (obj.equals(objArr2[i4])) {
                return i4;
            }
            i4++;
        }
        return -1;
    }

    public final boolean g() {
        return this.f1471b == 0;
    }

    public final boolean h() {
        return this.f1471b != 0;
    }

    public final int hashCode() {
        Object[] objArr = this.f1470a;
        int i4 = this.f1471b;
        int iHashCode = 0;
        for (int i5 = 0; i5 < i4; i5++) {
            Object obj = objArr[i5];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    public final boolean i(Object obj) {
        int iF = f(obj);
        if (iF < 0) {
            return false;
        }
        j(iF);
        return true;
    }

    public final Object j(int i4) {
        int i5;
        if (i4 < 0 || i4 >= (i5 = this.f1471b)) {
            m(i4);
            throw null;
        }
        Object[] objArr = this.f1470a;
        Object obj = objArr[i4];
        if (i4 != i5 - 1) {
            e3.l.P(objArr, objArr, i4, i4 + 1, i5);
        }
        int i6 = this.f1471b - 1;
        this.f1471b = i6;
        objArr[i6] = null;
        return obj;
    }

    public final void k(int i4, int i5) {
        int i6;
        if (i4 < 0 || i4 > (i6 = this.f1471b) || i5 < 0 || i5 > i6) {
            j.a.d("Start (" + i4 + ") and end (" + i5 + ") must be in 0.." + this.f1471b);
            throw null;
        }
        if (i5 < i4) {
            j.a.c("Start (" + i4 + ") is more than end (" + i5 + ')');
            throw null;
        }
        if (i5 != i4) {
            if (i5 < i6) {
                Object[] objArr = this.f1470a;
                e3.l.P(objArr, objArr, i4, i5, i6);
            }
            int i7 = this.f1471b;
            int i8 = i7 - (i5 - i4);
            e3.l.T(this.f1470a, i8, i7);
            this.f1471b = i8;
        }
    }

    public final void l(int i4, Object[] objArr) {
        p3.g.e(objArr, "oldContent");
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i4, (length * 3) / 2)];
        e3.l.P(objArr, objArr2, 0, 0, length);
        this.f1470a = objArr2;
    }

    public final void m(int i4) {
        StringBuilder sb = new StringBuilder("Index ");
        sb.append(i4);
        sb.append(" must be in 0..");
        sb.append(this.f1471b - 1);
        j.a.d(sb.toString());
        throw null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        Object[] objArr = this.f1470a;
        int i4 = this.f1471b;
        int i5 = 0;
        while (true) {
            if (i5 >= i4) {
                sb.append((CharSequence) "]");
                break;
            }
            Object obj = objArr[i5];
            if (i5 == -1) {
                sb.append((CharSequence) "...");
                break;
            }
            if (i5 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append((CharSequence) (obj == this ? "(this)" : String.valueOf(obj)));
            i5++;
        }
        String string = sb.toString();
        p3.g.d(string, "toString(...)");
        return string;
    }

    public /* synthetic */ b0() {
        this(16);
    }
}
