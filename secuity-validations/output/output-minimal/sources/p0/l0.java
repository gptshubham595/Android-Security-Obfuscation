package p0;

import android.graphics.Path;
import android.graphics.RectF;
import p0.m1;
import p0.o1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class l0 implements m1 {

    /* renamed from: b, reason: collision with root package name */
    private final Path f4030b;

    /* renamed from: c, reason: collision with root package name */
    private RectF f4031c;

    /* renamed from: d, reason: collision with root package name */
    private float[] f4032d;

    public l0(Path path) {
        this.f4030b = path;
    }

    private final void j(o0.g gVar) {
        if (Float.isNaN(gVar.e()) || Float.isNaN(gVar.h()) || Float.isNaN(gVar.f()) || Float.isNaN(gVar.c())) {
            m0.c("Invalid rectangle, make sure no value is NaN");
        }
    }

    @Override // p0.m1
    public void a(o0.g gVar, m1.b bVar) {
        j(gVar);
        if (this.f4031c == null) {
            this.f4031c = new RectF();
        }
        RectF rectF = this.f4031c;
        v3.n.b(rectF);
        rectF.set(gVar.e(), gVar.h(), gVar.f(), gVar.c());
        Path path = this.f4030b;
        RectF rectF2 = this.f4031c;
        v3.n.b(rectF2);
        path.addRect(rectF2, m0.d(bVar));
    }

    @Override // p0.m1
    public void b(o0.i iVar, m1.b bVar) {
        if (this.f4031c == null) {
            this.f4031c = new RectF();
        }
        RectF rectF = this.f4031c;
        v3.n.b(rectF);
        rectF.set(iVar.e(), iVar.g(), iVar.f(), iVar.a());
        if (this.f4032d == null) {
            this.f4032d = new float[8];
        }
        float[] fArr = this.f4032d;
        v3.n.b(fArr);
        fArr[0] = Float.intBitsToFloat((int) (iVar.h() >> 32));
        fArr[1] = Float.intBitsToFloat((int) (iVar.h() & 4294967295L));
        fArr[2] = Float.intBitsToFloat((int) (iVar.i() >> 32));
        fArr[3] = Float.intBitsToFloat((int) (iVar.i() & 4294967295L));
        fArr[4] = Float.intBitsToFloat((int) (iVar.c() >> 32));
        fArr[5] = Float.intBitsToFloat((int) (iVar.c() & 4294967295L));
        fArr[6] = Float.intBitsToFloat((int) (iVar.b() >> 32));
        fArr[7] = Float.intBitsToFloat((int) (iVar.b() & 4294967295L));
        Path path = this.f4030b;
        RectF rectF2 = this.f4031c;
        v3.n.b(rectF2);
        float[] fArr2 = this.f4032d;
        v3.n.b(fArr2);
        path.addRoundRect(rectF2, fArr2, m0.d(bVar));
    }

    @Override // p0.m1
    public boolean c() {
        return this.f4030b.isConvex();
    }

    @Override // p0.m1
    public boolean d(m1 m1Var, m1 m1Var2, int i5) {
        o1.a aVar = o1.f4045a;
        Path.Op op = o1.f(i5, aVar.a()) ? Path.Op.DIFFERENCE : o1.f(i5, aVar.b()) ? Path.Op.INTERSECT : o1.f(i5, aVar.c()) ? Path.Op.REVERSE_DIFFERENCE : o1.f(i5, aVar.d()) ? Path.Op.UNION : Path.Op.XOR;
        Path path = this.f4030b;
        if (!(m1Var instanceof l0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path pathI = ((l0) m1Var).i();
        if (m1Var2 instanceof l0) {
            return path.op(pathI, ((l0) m1Var2).i(), op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // p0.m1
    public void e() {
        this.f4030b.rewind();
    }

    @Override // p0.m1
    public o0.g getBounds() {
        if (this.f4031c == null) {
            this.f4031c = new RectF();
        }
        RectF rectF = this.f4031c;
        v3.n.b(rectF);
        this.f4030b.computeBounds(rectF, true);
        return new o0.g(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @Override // p0.m1
    public void h() {
        this.f4030b.reset();
    }

    public final Path i() {
        return this.f4030b;
    }

    @Override // p0.m1
    public boolean isEmpty() {
        return this.f4030b.isEmpty();
    }

    public /* synthetic */ l0(Path path, int i5, v3.h hVar) {
        this((i5 & 1) != 0 ? new Path() : path);
    }
}
