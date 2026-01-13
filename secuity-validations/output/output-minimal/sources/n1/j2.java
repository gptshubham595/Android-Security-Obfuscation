package n1;

import java.util.List;
import q1.h;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class j2 {

    /* renamed from: a, reason: collision with root package name */
    private final d f3638a;

    /* renamed from: b, reason: collision with root package name */
    private final o2 f3639b;

    /* renamed from: c, reason: collision with root package name */
    private final List f3640c;

    /* renamed from: d, reason: collision with root package name */
    private final int f3641d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f3642e;

    /* renamed from: f, reason: collision with root package name */
    private final int f3643f;

    /* renamed from: g, reason: collision with root package name */
    private final y1.d f3644g;

    /* renamed from: h, reason: collision with root package name */
    private final y1.s f3645h;

    /* renamed from: i, reason: collision with root package name */
    private final h.b f3646i;

    /* renamed from: j, reason: collision with root package name */
    private final long f3647j;

    /* renamed from: k, reason: collision with root package name */
    private q1.g f3648k;

    public /* synthetic */ j2(d dVar, o2 o2Var, List list, int i5, boolean z4, int i6, y1.d dVar2, y1.s sVar, h.b bVar, long j5, v3.h hVar) {
        this(dVar, o2Var, list, i5, z4, i6, dVar2, sVar, bVar, j5);
    }

    public final long a() {
        return this.f3647j;
    }

    public final y1.d b() {
        return this.f3644g;
    }

    public final h.b c() {
        return this.f3646i;
    }

    public final y1.s d() {
        return this.f3645h;
    }

    public final int e() {
        return this.f3641d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j2)) {
            return false;
        }
        j2 j2Var = (j2) obj;
        return v3.n.a(this.f3638a, j2Var.f3638a) && v3.n.a(this.f3639b, j2Var.f3639b) && v3.n.a(this.f3640c, j2Var.f3640c) && this.f3641d == j2Var.f3641d && this.f3642e == j2Var.f3642e && x1.s.g(this.f3643f, j2Var.f3643f) && v3.n.a(this.f3644g, j2Var.f3644g) && this.f3645h == j2Var.f3645h && v3.n.a(this.f3646i, j2Var.f3646i) && y1.b.f(this.f3647j, j2Var.f3647j);
    }

    public final int f() {
        return this.f3643f;
    }

    public final List g() {
        return this.f3640c;
    }

    public final boolean h() {
        return this.f3642e;
    }

    public int hashCode() {
        return (((((((((((((((((this.f3638a.hashCode() * 31) + this.f3639b.hashCode()) * 31) + this.f3640c.hashCode()) * 31) + this.f3641d) * 31) + Boolean.hashCode(this.f3642e)) * 31) + x1.s.h(this.f3643f)) * 31) + this.f3644g.hashCode()) * 31) + this.f3645h.hashCode()) * 31) + this.f3646i.hashCode()) * 31) + y1.b.o(this.f3647j);
    }

    public final o2 i() {
        return this.f3639b;
    }

    public final d j() {
        return this.f3638a;
    }

    public String toString() {
        return "TextLayoutInput(text=" + ((Object) this.f3638a) + ", style=" + this.f3639b + ", placeholders=" + this.f3640c + ", maxLines=" + this.f3641d + ", softWrap=" + this.f3642e + ", overflow=" + ((Object) x1.s.i(this.f3643f)) + ", density=" + this.f3644g + ", layoutDirection=" + this.f3645h + ", fontFamilyResolver=" + this.f3646i + ", constraints=" + ((Object) y1.b.p(this.f3647j)) + ')';
    }

    private j2(d dVar, o2 o2Var, List list, int i5, boolean z4, int i6, y1.d dVar2, y1.s sVar, q1.g gVar, h.b bVar, long j5) {
        this.f3638a = dVar;
        this.f3639b = o2Var;
        this.f3640c = list;
        this.f3641d = i5;
        this.f3642e = z4;
        this.f3643f = i6;
        this.f3644g = dVar2;
        this.f3645h = sVar;
        this.f3646i = bVar;
        this.f3647j = j5;
        this.f3648k = gVar;
    }

    private j2(d dVar, o2 o2Var, List list, int i5, boolean z4, int i6, y1.d dVar2, y1.s sVar, h.b bVar, long j5) {
        this(dVar, o2Var, list, i5, z4, i6, dVar2, sVar, (q1.g) null, bVar, j5);
    }
}
