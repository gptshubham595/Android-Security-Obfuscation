package n1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    private final t f3689a;

    /* renamed from: b, reason: collision with root package name */
    private final int f3690b;

    /* renamed from: c, reason: collision with root package name */
    private final int f3691c;

    /* renamed from: d, reason: collision with root package name */
    private int f3692d;

    /* renamed from: e, reason: collision with root package name */
    private int f3693e;

    /* renamed from: f, reason: collision with root package name */
    private float f3694f;

    /* renamed from: g, reason: collision with root package name */
    private float f3695g;

    public u(t tVar, int i5, int i6, int i7, int i8, float f5, float f6) {
        this.f3689a = tVar;
        this.f3690b = i5;
        this.f3691c = i6;
        this.f3692d = i7;
        this.f3693e = i8;
        this.f3694f = f5;
        this.f3695g = f6;
    }

    public final float a() {
        return this.f3695g;
    }

    public final int b() {
        return this.f3691c;
    }

    public final int c() {
        return this.f3693e;
    }

    public final int d() {
        return this.f3691c - this.f3690b;
    }

    public final t e() {
        return this.f3689a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return v3.n.a(this.f3689a, uVar.f3689a) && this.f3690b == uVar.f3690b && this.f3691c == uVar.f3691c && this.f3692d == uVar.f3692d && this.f3693e == uVar.f3693e && Float.compare(this.f3694f, uVar.f3694f) == 0 && Float.compare(this.f3695g, uVar.f3695g) == 0;
    }

    public final int f() {
        return this.f3690b;
    }

    public final int g() {
        return this.f3692d;
    }

    public final float h() {
        return this.f3694f;
    }

    public int hashCode() {
        return (((((((((((this.f3689a.hashCode() * 31) + Integer.hashCode(this.f3690b)) * 31) + Integer.hashCode(this.f3691c)) * 31) + Integer.hashCode(this.f3692d)) * 31) + Integer.hashCode(this.f3693e)) * 31) + Float.hashCode(this.f3694f)) * 31) + Float.hashCode(this.f3695g);
    }

    public final o0.g i(o0.g gVar) {
        float f5 = this.f3694f;
        return gVar.n(o0.f.e((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L)));
    }

    public final int j(int i5) {
        return i5 + this.f3690b;
    }

    public final int k(int i5) {
        return i5 + this.f3692d;
    }

    public final float l(float f5) {
        return f5 + this.f3694f;
    }

    public final int m(int i5) {
        return y3.g.l(i5, this.f3690b, this.f3691c) - this.f3690b;
    }

    public final int n(int i5) {
        return i5 - this.f3692d;
    }

    public final float o(float f5) {
        return f5 - this.f3694f;
    }

    public String toString() {
        return "ParagraphInfo(paragraph=" + this.f3689a + ", startIndex=" + this.f3690b + ", endIndex=" + this.f3691c + ", startLineIndex=" + this.f3692d + ", endLineIndex=" + this.f3693e + ", top=" + this.f3694f + ", bottom=" + this.f3695g + ')';
    }
}
