package i;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class r0 {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f2643a;

    /* renamed from: b, reason: collision with root package name */
    public int f2644b;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.l {
        a() {
            super(1);
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final CharSequence i(Object obj) {
            return obj == r0.this ? "(this)" : String.valueOf(obj);
        }
    }

    public /* synthetic */ r0(int i5, v3.h hVar) {
        this(i5);
    }

    public static /* synthetic */ String i(r0 r0Var, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i5, CharSequence charSequence4, u3.l lVar, int i6, Object obj) {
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
        if ((i6 & 32) != 0) {
            lVar = null;
        }
        CharSequence charSequence5 = charSequence4;
        u3.l lVar2 = lVar;
        return r0Var.h(charSequence, charSequence2, charSequence3, i5, charSequence5, lVar2);
    }

    public final boolean a(Object obj) {
        return e(obj) >= 0;
    }

    public final Object b() {
        if (f()) {
            j.d.d("ObjectList is empty.");
        }
        return this.f2643a[0];
    }

    public final Object c(int i5) {
        if (i5 < 0 || i5 >= this.f2644b) {
            j(i5);
        }
        return this.f2643a[i5];
    }

    public final int d() {
        return this.f2644b;
    }

    public final int e(Object obj) {
        int i5 = 0;
        if (obj == null) {
            Object[] objArr = this.f2643a;
            int i6 = this.f2644b;
            while (i5 < i6) {
                if (objArr[i5] == null) {
                    return i5;
                }
                i5++;
            }
            return -1;
        }
        Object[] objArr2 = this.f2643a;
        int i7 = this.f2644b;
        while (i5 < i7) {
            if (obj.equals(objArr2[i5])) {
                return i5;
            }
            i5++;
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (obj instanceof r0) {
            r0 r0Var = (r0) obj;
            int i5 = r0Var.f2644b;
            int i6 = this.f2644b;
            if (i5 == i6) {
                Object[] objArr = this.f2643a;
                Object[] objArr2 = r0Var.f2643a;
                y3.f fVarO = y3.g.o(0, i6);
                int iD = fVarO.d();
                int iH = fVarO.h();
                if (iD > iH) {
                    return true;
                }
                while (v3.n.a(objArr[iD], objArr2[iD])) {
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

    public final boolean f() {
        return this.f2644b == 0;
    }

    public final boolean g() {
        return this.f2644b != 0;
    }

    public final String h(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i5, CharSequence charSequence4, u3.l lVar) {
        v3.n.e(charSequence, "separator");
        v3.n.e(charSequence2, "prefix");
        v3.n.e(charSequence3, "postfix");
        v3.n.e(charSequence4, "truncated");
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        Object[] objArr = this.f2643a;
        int i6 = this.f2644b;
        int i7 = 0;
        while (true) {
            if (i7 >= i6) {
                sb.append(charSequence3);
                break;
            }
            Object obj = objArr[i7];
            if (i7 == i5) {
                sb.append(charSequence4);
                break;
            }
            if (i7 != 0) {
                sb.append(charSequence);
            }
            if (lVar == null) {
                sb.append(obj);
            } else {
                sb.append((CharSequence) lVar.i(obj));
            }
            i7++;
        }
        String string = sb.toString();
        v3.n.d(string, "toString(...)");
        return string;
    }

    public int hashCode() {
        Object[] objArr = this.f2643a;
        int i5 = this.f2644b;
        int iHashCode = 0;
        for (int i6 = 0; i6 < i5; i6++) {
            Object obj = objArr[i6];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    public final void j(int i5) {
        StringBuilder sb = new StringBuilder();
        sb.append("Index ");
        sb.append(i5);
        sb.append(" must be in 0..");
        sb.append(this.f2644b - 1);
        j.d.c(sb.toString());
    }

    public String toString() {
        return i(this, null, "[", "]", 0, null, new a(), 25, null);
    }

    private r0(int i5) {
        this.f2643a = i5 == 0 ? s0.f2651a : new Object[i5];
    }
}
