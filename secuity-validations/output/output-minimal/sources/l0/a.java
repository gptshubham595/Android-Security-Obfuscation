package l0;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import p0.e0;
import p0.q0;
import r0.a;
import u3.l;
import y1.s;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a extends View.DragShadowBuilder {

    /* renamed from: a, reason: collision with root package name */
    private final y1.d f3361a;

    /* renamed from: b, reason: collision with root package name */
    private final long f3362b;

    /* renamed from: c, reason: collision with root package name */
    private final l f3363c;

    public /* synthetic */ a(y1.d dVar, long j5, l lVar, v3.h hVar) {
        this(dVar, j5, lVar);
    }

    @Override // android.view.View.DragShadowBuilder
    public void onDrawShadow(Canvas canvas) {
        r0.a aVar = new r0.a();
        y1.d dVar = this.f3361a;
        long j5 = this.f3362b;
        s sVar = s.f6144m;
        q0 q0VarA = e0.a(canvas);
        l lVar = this.f3363c;
        a.C0081a c0081aF = aVar.F();
        y1.d dVarA = c0081aF.a();
        s sVarB = c0081aF.b();
        q0 q0VarC = c0081aF.c();
        long jD = c0081aF.d();
        a.C0081a c0081aF2 = aVar.F();
        c0081aF2.j(dVar);
        c0081aF2.k(sVar);
        c0081aF2.i(q0VarA);
        c0081aF2.l(j5);
        q0VarA.i();
        lVar.i(aVar);
        q0VarA.h();
        a.C0081a c0081aF3 = aVar.F();
        c0081aF3.j(dVarA);
        c0081aF3.k(sVarB);
        c0081aF3.i(q0VarC);
        c0081aF3.l(jD);
    }

    @Override // android.view.View.DragShadowBuilder
    public void onProvideShadowMetrics(Point point, Point point2) {
        y1.d dVar = this.f3361a;
        point.set(dVar.o0(dVar.M0(Float.intBitsToFloat((int) (this.f3362b >> 32)))), dVar.o0(dVar.M0(Float.intBitsToFloat((int) (this.f3362b & 4294967295L)))));
        point2.set(point.x / 2, point.y / 2);
    }

    private a(y1.d dVar, long j5, l lVar) {
        this.f3361a = dVar;
        this.f3362b = j5;
        this.f3363c = lVar;
    }
}
