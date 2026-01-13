package b1;

import android.graphics.Rect;
import android.view.View;
import java.util.Comparator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final /* synthetic */ class a0 implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f308a;

    public /* synthetic */ a0(int i4) {
        this.f308a = i4;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f308a) {
            case 0:
                k0 k0Var = (k0) obj;
                k0 k0Var2 = (k0) obj2;
                float f4 = k0Var.G.f469p.D;
                float f5 = k0Var2.G.f469p.D;
                return f4 == f5 ? p3.g.f(k0Var.s(), k0Var2.s()) : Float.compare(f4, f5);
            case 1:
                View view = (View) obj;
                View view2 = (View) obj2;
                if (view == view2) {
                    return 0;
                }
                i.f0 f0Var = c1.u1.f851d;
                Object objG = f0Var.g(view);
                p3.g.b(objG);
                Rect rect = (Rect) objG;
                Object objG2 = f0Var.g(view2);
                p3.g.b(objG2);
                Rect rect2 = (Rect) objG2;
                int i4 = rect.top - rect2.top;
                return i4 == 0 ? rect.bottom - rect2.bottom : i4;
            case 2:
                View view3 = (View) obj;
                View view4 = (View) obj2;
                if (view3 == view4) {
                    return 0;
                }
                i.f0 f0Var2 = c1.u1.f851d;
                Object objG3 = f0Var2.g(view3);
                p3.g.b(objG3);
                Rect rect3 = (Rect) objG3;
                Object objG4 = f0Var2.g(view4);
                p3.g.b(objG4);
                Rect rect4 = (Rect) objG4;
                int i5 = rect3.left - rect4.left;
                return i5 == 0 ? (rect3.right - rect4.right) * c1.u1.f850c : c1.u1.f850c * i5;
            case 3:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i6 = 0; i6 < bArr.length; i6++) {
                    byte b2 = bArr[i6];
                    byte b5 = bArr2[i6];
                    if (b2 != b5) {
                        return b2 - b5;
                    }
                }
                return 0;
            case 4:
                d3.h hVar = (d3.h) obj;
                d3.h hVar2 = (d3.h) obj2;
                return (((Number) hVar.f1053e).intValue() - ((Number) hVar.f1052d).intValue()) - (((Number) hVar2.f1053e).intValue() - ((Number) hVar2.f1052d).intValue());
            default:
                return p3.g.f(((v.n0) obj).f3272b, ((v.n0) obj2).f3272b);
        }
    }
}
