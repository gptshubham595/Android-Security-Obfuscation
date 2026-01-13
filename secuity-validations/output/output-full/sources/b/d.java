package b;

import android.view.View;
import android.view.Window;
import androidx.lifecycle.q0;
import com.example.sample.MainActivity;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements androidx.lifecycle.s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f251d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f252e;

    public /* synthetic */ d(int i4, Object obj) {
        this.f251d = i4;
        this.f252e = obj;
    }

    @Override // androidx.lifecycle.s
    public final void b(androidx.lifecycle.u uVar, androidx.lifecycle.o oVar) {
        Window window;
        View viewPeekDecorView;
        switch (this.f251d) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.f252e;
                if (oVar == androidx.lifecycle.o.ON_STOP && (window = mainActivity.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                    viewPeekDecorView.cancelPendingInputEvents();
                    break;
                }
                break;
            case 1:
                MainActivity mainActivity2 = (MainActivity) this.f252e;
                if (oVar == androidx.lifecycle.o.ON_DESTROY) {
                    mainActivity2.f267e.f1003b = null;
                    if (!mainActivity2.isChangingConfigurations()) {
                        LinkedHashMap linkedHashMap = mainActivity2.c().f229a;
                        Iterator it = linkedHashMap.values().iterator();
                        while (it.hasNext()) {
                            ((q0) it.next()).a();
                        }
                        linkedHashMap.clear();
                    }
                    h hVar = mainActivity2.f271i;
                    MainActivity mainActivity3 = hVar.f260g;
                    mainActivity3.getWindow().getDecorView().removeCallbacks(hVar);
                    mainActivity3.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(hVar);
                    break;
                }
                break;
            default:
                x2.a aVar = (x2.a) this.f252e;
                if (oVar != androidx.lifecycle.o.ON_START) {
                    if (oVar == androidx.lifecycle.o.ON_STOP) {
                        aVar.f3759h = false;
                        break;
                    }
                } else {
                    aVar.f3759h = true;
                    break;
                }
                break;
        }
    }
}
