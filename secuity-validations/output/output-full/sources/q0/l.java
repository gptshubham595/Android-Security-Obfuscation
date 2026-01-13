package q0;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;
import b1.m;
import c1.i2;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class l extends View {

    /* renamed from: n, reason: collision with root package name */
    public static final i2 f2632n = new i2(1);

    /* renamed from: d, reason: collision with root package name */
    public final r0.a f2633d;

    /* renamed from: e, reason: collision with root package name */
    public final n0.k f2634e;

    /* renamed from: f, reason: collision with root package name */
    public final p0.b f2635f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f2636g;

    /* renamed from: h, reason: collision with root package name */
    public Outline f2637h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f2638i;

    /* renamed from: j, reason: collision with root package name */
    public w1.c f2639j;

    /* renamed from: k, reason: collision with root package name */
    public w1.i f2640k;

    /* renamed from: l, reason: collision with root package name */
    public o3.c f2641l;

    /* renamed from: m, reason: collision with root package name */
    public b f2642m;

    public l(r0.a aVar, n0.k kVar, p0.b bVar) {
        super(aVar.getContext());
        this.f2633d = aVar;
        this.f2634e = kVar;
        this.f2635f = bVar;
        setOutlineProvider(f2632n);
        this.f2638i = true;
        this.f2639j = p0.c.f2500a;
        this.f2640k = w1.i.f3639d;
        d.f2568a.getClass();
        this.f2641l = a.f2541g;
        setWillNotDraw(false);
        setClipBounds(null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        n0.k kVar = this.f2634e;
        n0.a aVar = kVar.f2265a;
        Canvas canvas2 = aVar.f2249a;
        aVar.f2249a = canvas;
        w1.c cVar = this.f2639j;
        w1.i iVar = this.f2640k;
        float width = getWidth();
        float height = getHeight();
        long jFloatToRawIntBits = (Float.floatToRawIntBits(height) & 4294967295L) | (Float.floatToRawIntBits(width) << 32);
        b bVar = this.f2642m;
        o3.c cVar2 = this.f2641l;
        p0.b bVar2 = this.f2635f;
        m mVar = bVar2.f2497e;
        p0.a aVar2 = ((p0.b) mVar.f451c).f2496d;
        w1.c cVar3 = aVar2.f2492a;
        w1.i iVar2 = aVar2.f2493b;
        n0.j jVarP = mVar.p();
        m mVar2 = bVar2.f2497e;
        long jQ = mVar2.q();
        b bVar3 = (b) mVar2.f450b;
        mVar2.x(cVar);
        mVar2.y(iVar);
        mVar2.w(aVar);
        mVar2.z(jFloatToRawIntBits);
        mVar2.f450b = bVar;
        aVar.b();
        try {
            cVar2.h(bVar2);
            aVar.a();
            mVar2.x(cVar3);
            mVar2.y(iVar2);
            mVar2.w(jVarP);
            mVar2.z(jQ);
            mVar2.f450b = bVar3;
            kVar.f2265a.f2249a = canvas2;
            this.f2636g = false;
        } catch (Throwable th) {
            aVar.a();
            mVar2.x(cVar3);
            mVar2.y(iVar2);
            mVar2.w(jVarP);
            mVar2.z(jQ);
            mVar2.f450b = bVar3;
            throw th;
        }
    }

    public final boolean getCanUseCompositingLayer$ui_graphics_release() {
        return this.f2638i;
    }

    public final n0.k getCanvasHolder() {
        return this.f2634e;
    }

    public final View getOwnerView() {
        return this.f2633d;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f2638i;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.f2636g) {
            return;
        }
        this.f2636g = true;
        super.invalidate();
    }

    public final void setCanUseCompositingLayer$ui_graphics_release(boolean z4) {
        if (this.f2638i != z4) {
            this.f2638i = z4;
            invalidate();
        }
    }

    public final void setInvalidated(boolean z4) {
        this.f2636g = z4;
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
    }
}
