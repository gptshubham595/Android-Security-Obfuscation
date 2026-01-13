package k0;

import android.view.DragEvent;
import android.view.View;
import androidx.compose.ui.draganddrop.AndroidDragAndDropManager$modifier$1;
import b1.b1;
import b1.d2;
import h0.l;
import i.g;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a implements View.OnDragListener, b {

    /* renamed from: a, reason: collision with root package name */
    public final e f1854a;

    /* renamed from: b, reason: collision with root package name */
    public final g f1855b;

    /* renamed from: c, reason: collision with root package name */
    public final AndroidDragAndDropManager$modifier$1 f1856c;

    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.draganddrop.AndroidDragAndDropManager$modifier$1] */
    public a() {
        e eVar = new e();
        eVar.f1864t = 0L;
        this.f1854a = eVar;
        this.f1855b = new g();
        this.f1856c = new b1() { // from class: androidx.compose.ui.draganddrop.AndroidDragAndDropManager$modifier$1
            @Override // b1.b1
            public final l d() {
                return this.f136a.f1854a;
            }

            @Override // b1.b1
            public final /* bridge */ /* synthetic */ void e(l lVar) {
            }

            public final boolean equals(Object obj) {
                return obj == this;
            }

            public final int hashCode() {
                return this.f136a.f1854a.hashCode();
            }
        };
    }

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        a1.d dVar = new a1.d(9, dragEvent);
        int action = dragEvent.getAction();
        d2 d2Var = d2.f336d;
        g gVar = this.f1855b;
        e eVar = this.f1854a;
        switch (action) {
            case 1:
                p3.l lVar = new p3.l();
                b1.a aVar = new b1.a(dVar, eVar, lVar);
                if (aVar.h(eVar) == d2Var) {
                    b1.l.s(eVar, aVar);
                }
                boolean z4 = lVar.f2528d;
                gVar.getClass();
                i.b bVar = new i.b(gVar);
                while (bVar.hasNext()) {
                    ((e) bVar.next()).c0(dVar);
                }
                break;
            case 2:
                eVar.b0(dVar);
                break;
            case 4:
                b1.a aVar2 = new b1.a(13, dVar);
                if (aVar2.h(eVar) == d2Var) {
                    b1.l.s(eVar, aVar2);
                }
                gVar.clear();
                break;
            case 5:
                eVar.Z(dVar);
                break;
            case 6:
                eVar.a0(dVar);
                break;
        }
        return false;
    }
}
