package i0;

import android.graphics.Rect;
import android.view.autofill.AutofillManager;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b extends p3.h implements o3.g {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f1612e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1613f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, int i4) {
        super(4);
        this.f1612e = cVar;
        this.f1613f = i4;
    }

    @Override // o3.g
    public final Object d(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        int iIntValue3 = ((Number) obj3).intValue();
        int iIntValue4 = ((Number) obj4).intValue();
        c cVar = this.f1612e;
        a1.d dVar = cVar.f1614a;
        ((AutofillManager) dVar.f37e).notifyViewEntered(cVar.f1616c, this.f1613f, new Rect(iIntValue, iIntValue2, iIntValue3, iIntValue4));
        return d3.n.f1059a;
    }
}
