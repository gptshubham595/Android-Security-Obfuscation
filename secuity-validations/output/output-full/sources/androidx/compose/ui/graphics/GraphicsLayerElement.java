package androidx.compose.ui.graphics;

import b1.b1;
import b1.c;
import b1.k1;
import h0.l;
import n0.a0;
import n0.v;
import n0.y;
import n0.z;
import p3.g;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
final class GraphicsLayerElement extends b1 {

    /* renamed from: a, reason: collision with root package name */
    public final float f138a;

    /* renamed from: b, reason: collision with root package name */
    public final long f139b;

    /* renamed from: c, reason: collision with root package name */
    public final y f140c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f141d;

    /* renamed from: e, reason: collision with root package name */
    public final long f142e;

    /* renamed from: f, reason: collision with root package name */
    public final long f143f;

    public GraphicsLayerElement(float f4, long j4, y yVar, boolean z4, long j5, long j6) {
        this.f138a = f4;
        this.f139b = j4;
        this.f140c = yVar;
        this.f141d = z4;
        this.f142e = j5;
        this.f143f = j6;
    }

    @Override // b1.b1
    public final l d() {
        z zVar = new z();
        zVar.f2303r = 1.0f;
        zVar.f2304s = 1.0f;
        zVar.f2305t = 1.0f;
        zVar.f2306u = this.f138a;
        zVar.f2307v = 8.0f;
        zVar.f2308w = this.f139b;
        zVar.f2309x = this.f140c;
        zVar.f2310y = this.f141d;
        zVar.f2311z = this.f142e;
        zVar.A = this.f143f;
        zVar.B = 3;
        zVar.C = new b1.a(14, zVar);
        return zVar;
    }

    @Override // b1.b1
    public final void e(l lVar) {
        z zVar = (z) lVar;
        zVar.f2303r = 1.0f;
        zVar.f2304s = 1.0f;
        zVar.f2305t = 1.0f;
        zVar.f2306u = this.f138a;
        zVar.f2307v = 8.0f;
        zVar.f2308w = this.f139b;
        zVar.f2309x = this.f140c;
        zVar.f2310y = this.f141d;
        zVar.f2311z = this.f142e;
        zVar.A = this.f143f;
        zVar.B = 3;
        k1 k1Var = b1.l.o(zVar, 2).f429r;
        if (k1Var != null) {
            k1Var.P0(zVar.C, true);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GraphicsLayerElement) {
            GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) obj;
            if (Float.compare(1.0f, 1.0f) == 0 && Float.compare(1.0f, 1.0f) == 0 && Float.compare(1.0f, 1.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.f138a, graphicsLayerElement.f138a) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(8.0f, 8.0f) == 0) {
                long j4 = graphicsLayerElement.f139b;
                int i4 = a0.f2251b;
                if (this.f139b == j4 && g.a(this.f140c, graphicsLayerElement.f140c) && this.f141d == graphicsLayerElement.f141d && n0.l.c(this.f142e, graphicsLayerElement.f142e) && n0.l.c(this.f143f, graphicsLayerElement.f143f)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iA = c.a(8.0f, c.a(0.0f, c.a(0.0f, c.a(0.0f, c.a(this.f138a, c.a(0.0f, c.a(0.0f, c.a(1.0f, c.a(1.0f, Float.hashCode(1.0f) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i4 = a0.f2251b;
        int iHashCode = (Boolean.hashCode(this.f141d) + ((this.f140c.hashCode() + c.c(iA, 31, this.f139b)) * 31)) * 961;
        int i5 = n0.l.f2271g;
        return c.b(3, c.b(0, c.c(c.c(iHashCode, 31, this.f142e), 31, this.f143f), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GraphicsLayerElement(scaleX=1.0, scaleY=1.0, alpha=1.0, translationX=0.0, translationY=0.0, shadowElevation=");
        sb.append(this.f138a);
        sb.append(", rotationX=0.0, rotationY=0.0, rotationZ=0.0, cameraDistance=8.0, transformOrigin=");
        int i4 = a0.f2251b;
        sb.append((Object) ("TransformOrigin(packedValue=" + this.f139b + ')'));
        sb.append(", shape=");
        sb.append(this.f140c);
        sb.append(", clip=");
        sb.append(this.f141d);
        sb.append(", renderEffect=null, ambientShadowColor=");
        c.g(this.f142e, sb, ", spotShadowColor=");
        sb.append((Object) n0.l.i(this.f143f));
        sb.append(", compositingStrategy=CompositingStrategy(value=0), blendMode=");
        sb.append((Object) v.q(3));
        sb.append(", colorFilter=null)");
        return sb.toString();
    }
}
