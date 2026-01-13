package i0;

import android.graphics.Rect;
import android.view.autofill.AutofillId;
import c1.i0;
import c1.w;
import i1.o;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c extends i {

    /* renamed from: a, reason: collision with root package name */
    public final a1.d f1614a;

    /* renamed from: b, reason: collision with root package name */
    public final o f1615b;

    /* renamed from: c, reason: collision with root package name */
    public final w f1616c;

    /* renamed from: d, reason: collision with root package name */
    public final j1.a f1617d;

    /* renamed from: e, reason: collision with root package name */
    public final String f1618e;

    /* renamed from: f, reason: collision with root package name */
    public final AutofillId f1619f;

    /* renamed from: g, reason: collision with root package name */
    public final i.w f1620g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f1621h;

    public c(a1.d dVar, o oVar, w wVar, j1.a aVar, String str) {
        this.f1614a = dVar;
        this.f1615b = oVar;
        this.f1616c = wVar;
        this.f1617d = aVar;
        this.f1618e = str;
        new Rect();
        wVar.setImportantForAutofill(1);
        e1.a aVarQ = a.a.q(wVar);
        AutofillId autofillIdC = aVarQ != null ? i0.c(aVarQ.f1112a) : null;
        if (autofillIdC == null) {
            throw b1.c.d("Required value was null.");
        }
        this.f1619f = autofillIdC;
        this.f1620g = new i.w();
    }
}
