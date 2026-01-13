package s;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final n.b f2824a;

    /* renamed from: b, reason: collision with root package name */
    public final n.b f2825b;

    /* renamed from: c, reason: collision with root package name */
    public final n.b f2826c;

    /* renamed from: d, reason: collision with root package name */
    public final n.b f2827d;

    /* renamed from: e, reason: collision with root package name */
    public final n.b f2828e;

    public v() {
        n.b bVar = u.f2819a;
        n.b bVar2 = u.f2820b;
        n.b bVar3 = u.f2821c;
        n.b bVar4 = u.f2822d;
        n.b bVar5 = u.f2823e;
        this.f2824a = bVar;
        this.f2825b = bVar2;
        this.f2826c = bVar3;
        this.f2827d = bVar4;
        this.f2828e = bVar5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return p3.g.a(this.f2824a, vVar.f2824a) && p3.g.a(this.f2825b, vVar.f2825b) && p3.g.a(this.f2826c, vVar.f2826c) && p3.g.a(this.f2827d, vVar.f2827d) && p3.g.a(this.f2828e, vVar.f2828e);
    }

    public final int hashCode() {
        return this.f2828e.hashCode() + ((this.f2827d.hashCode() + ((this.f2826c.hashCode() + ((this.f2825b.hashCode() + (this.f2824a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.f2824a + ", small=" + this.f2825b + ", medium=" + this.f2826c + ", large=" + this.f2827d + ", extraLarge=" + this.f2828e + ')';
    }
}
