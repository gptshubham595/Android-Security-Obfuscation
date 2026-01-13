package w1;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import o0.k;
import p0.t1;
import u1.j;
import v.k4;
import v.n4;
import v.t4;
import v.v1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class d extends CharacterStyle implements UpdateAppearance {

    /* renamed from: m, reason: collision with root package name */
    private final t1 f5846m;

    /* renamed from: n, reason: collision with root package name */
    private final float f5847n;

    /* renamed from: o, reason: collision with root package name */
    private final v1 f5848o = n4.c(k.c(k.f3837b.a()), null, 2, null);

    /* renamed from: p, reason: collision with root package name */
    private final t4 f5849p = k4.b(new u3.a() { // from class: w1.c
        @Override // u3.a
        public final Object a() {
            return d.d(this.f5845m);
        }
    });

    public d(t1 t1Var, float f5) {
        this.f5846m = t1Var;
        this.f5847n = f5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Shader d(d dVar) {
        if (dVar.b() == 9205357640488583168L || k.i(dVar.b())) {
            return null;
        }
        return dVar.f5846m.b(dVar.b());
    }

    public final long b() {
        return ((k) this.f5848o.getValue()).k();
    }

    public final void c(long j5) {
        this.f5848o.setValue(k.c(j5));
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        j.a(textPaint, this.f5847n);
        textPaint.setShader((Shader) this.f5849p.getValue());
    }
}
