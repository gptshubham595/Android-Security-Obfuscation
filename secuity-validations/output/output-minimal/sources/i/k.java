package i;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public int[] f2578a;

    /* renamed from: b, reason: collision with root package name */
    public int f2579b;

    public /* synthetic */ k(int i5, v3.h hVar) {
        this(i5);
    }

    public static /* synthetic */ String d(k kVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i5, CharSequence charSequence4, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
        }
        if ((i6 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i6 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i6 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i6 & 8) != 0) {
            i5 = -1;
        }
        if ((i6 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence5 = charSequence4;
        CharSequence charSequence6 = charSequence3;
        return kVar.c(charSequence, charSequence2, charSequence6, i5, charSequence5);
    }

    public final int a() {
        if (this.f2579b == 0) {
            j.d.d("IntList is empty.");
        }
        return this.f2578a[0];
    }

    public final int b(int i5) {
        if (i5 < 0 || i5 >= this.f2579b) {
            j.d.c("Index must be between 0 and size");
        }
        return this.f2578a[i5];
    }

    public final String c(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i5, CharSequence charSequence4) {
        v3.n.e(charSequence, "separator");
        v3.n.e(charSequence2, "prefix");
        v3.n.e(charSequence3, "postfix");
        v3.n.e(charSequence4, "truncated");
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        int[] iArr = this.f2578a;
        int i6 = this.f2579b;
        int i7 = 0;
        while (true) {
            if (i7 >= i6) {
                sb.append(charSequence3);
                break;
            }
            int i8 = iArr[i7];
            if (i7 == i5) {
                sb.append(charSequence4);
                break;
            }
            if (i7 != 0) {
                sb.append(charSequence);
            }
            sb.append(i8);
            i7++;
        }
        String string = sb.toString();
        v3.n.d(string, "toString(...)");
        return string;
    }

    public final int e() {
        if (this.f2579b == 0) {
            j.d.d("IntList is empty.");
        }
        return this.f2578a[this.f2579b - 1];
    }

    public boolean equals(Object obj) {
        if (obj instanceof k) {
            k kVar = (k) obj;
            int i5 = kVar.f2579b;
            int i6 = this.f2579b;
            if (i5 == i6) {
                int[] iArr = this.f2578a;
                int[] iArr2 = kVar.f2578a;
                y3.f fVarO = y3.g.o(0, i6);
                int iD = fVarO.d();
                int iH = fVarO.h();
                if (iD > iH) {
                    return true;
                }
                while (iArr[iD] == iArr2[iD]) {
                    if (iD == iH) {
                        return true;
                    }
                    iD++;
                }
                return false;
            }
        }
        return false;
    }

    public int hashCode() {
        int[] iArr = this.f2578a;
        int i5 = this.f2579b;
        int iHashCode = 0;
        for (int i6 = 0; i6 < i5; i6++) {
            iHashCode += Integer.hashCode(iArr[i6]) * 31;
        }
        return iHashCode;
    }

    public String toString() {
        return d(this, null, "[", "]", 0, null, 25, null);
    }

    private k(int i5) {
        this.f2578a = i5 == 0 ? p.a() : new int[i5];
    }
}
