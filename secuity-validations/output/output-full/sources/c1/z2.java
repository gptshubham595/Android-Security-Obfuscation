package c1;

import com.example.sample.R;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class z2 implements v.t, androidx.lifecycle.s {

    /* renamed from: d, reason: collision with root package name */
    public final w f967d;

    /* renamed from: e, reason: collision with root package name */
    public final v.x f968e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f969f;

    /* renamed from: g, reason: collision with root package name */
    public androidx.lifecycle.w f970g;

    /* renamed from: h, reason: collision with root package name */
    public o3.e f971h = k1.f730a;

    public z2(w wVar, v.x xVar) {
        this.f967d = wVar;
        this.f968e = xVar;
    }

    @Override // androidx.lifecycle.s
    public final void b(androidx.lifecycle.u uVar, androidx.lifecycle.o oVar) {
        if (oVar == androidx.lifecycle.o.ON_DESTROY) {
            e();
        } else {
            if (oVar != androidx.lifecycle.o.ON_CREATE || this.f969f) {
                return;
            }
            f(this.f971h);
        }
    }

    public final void e() {
        if (!this.f969f) {
            this.f969f = true;
            this.f967d.getView().setTag(R.id.wrapped_composition_tag, null);
            androidx.lifecycle.w wVar = this.f970g;
            if (wVar != null) {
                wVar.f(this);
            }
        }
        this.f968e.l();
    }

    public final void f(o3.e eVar) {
        this.f967d.setOnViewTreeOwnersAvailable(new p0(5, this, eVar));
    }
}
