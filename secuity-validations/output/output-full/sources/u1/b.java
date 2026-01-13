package u1;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import b1.m;
import f0.w;
import m0.e;
import n0.i;
import s1.j;
import v.e0;
import v.h1;
import v.l2;
import v.y;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b extends CharacterStyle implements UpdateAppearance {

    /* renamed from: d, reason: collision with root package name */
    public final float f3074d;

    /* renamed from: e, reason: collision with root package name */
    public final h1 f3075e = y.k(new e(9205357640488583168L));

    /* renamed from: f, reason: collision with root package name */
    public final e0 f3076f;

    public b(i iVar, float f4) {
        this.f3074d = f4;
        w wVar = new w(1, this);
        m mVar = l2.f3262a;
        this.f3076f = new e0(wVar);
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        j.a(textPaint, this.f3074d);
        textPaint.setShader((Shader) this.f3076f.getValue());
    }
}
