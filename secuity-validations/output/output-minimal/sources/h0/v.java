package h0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class v {

    /* renamed from: a, reason: collision with root package name */
    private final String f2407a;

    /* renamed from: b, reason: collision with root package name */
    private int f2408b;

    public v(String str) {
        this.f2407a = str;
    }

    public static /* synthetic */ void b(v vVar, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i5 = 1;
        }
        vVar.a(i5);
    }

    public final void a(int i5) {
        this.f2408b += i5;
    }

    public final boolean c() {
        return this.f2408b >= this.f2407a.length();
    }

    public final char d() {
        return this.f2407a.charAt(this.f2408b);
    }

    public final void e(char c5) throws t {
        if (h(c5)) {
            return;
        }
        m("expected " + c5);
        throw new i3.f();
    }

    public final String f() {
        return this.f2407a;
    }

    public final int g() {
        return this.f2408b;
    }

    public final boolean h(char c5) {
        return this.f2408b < this.f2407a.length() && this.f2407a.charAt(this.f2408b) == c5;
    }

    public final void i(String str) {
        while (this.f2408b < this.f2407a.length() && !b4.e.y(str, this.f2407a.charAt(this.f2408b), false, 2, null)) {
            this.f2408b++;
        }
    }

    public final int j(String str) throws t {
        Integer numI = b4.e.i(k(str));
        if (numI != null) {
            return numI.intValue();
        }
        m("expected int");
        throw new i3.f();
    }

    public final String k(String str) {
        int i5 = this.f2408b;
        i(str);
        int i6 = this.f2408b;
        if (i6 <= i5) {
            return "";
        }
        String strSubstring = this.f2407a.substring(i5, i6);
        v3.n.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final String l() {
        String str = this.f2407a;
        String strSubstring = str.substring(this.f2408b, str.length());
        v3.n.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final Void m(String str) throws t {
        int iMin = Math.min(this.f2408b, this.f2407a.length());
        StringBuilder sb = new StringBuilder();
        sb.append("Error while parsing source information: ");
        sb.append(str);
        sb.append(" at ");
        String strSubstring = this.f2407a.substring(0, iMin);
        v3.n.d(strSubstring, "substring(...)");
        sb.append(strSubstring);
        sb.append('|');
        String strSubstring2 = this.f2407a.substring(iMin);
        v3.n.d(strSubstring2, "substring(...)");
        sb.append(strSubstring2);
        throw new t(sb.toString());
    }
}
