package j0;

import android.util.SparseArray;
import android.view.ViewStructure;
import android.view.autofill.AutofillValue;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class h {
    public static final void a(d dVar, SparseArray sparseArray) {
        if (dVar.b().a().isEmpty()) {
            return;
        }
        int size = sparseArray.size();
        for (int i5 = 0; i5 < size; i5++) {
            int iKeyAt = sparseArray.keyAt(i5);
            AutofillValue autofillValueA = e.a(sparseArray.get(iKeyAt));
            x xVar = x.f2895a;
            if (xVar.e(autofillValueA)) {
                dVar.b().b(iKeyAt, xVar.B(autofillValueA).toString());
            } else {
                if (xVar.c(autofillValueA)) {
                    throw new i3.m("An operation is not implemented: b/138604541: Add onFill() callback for date");
                }
                if (xVar.d(autofillValueA)) {
                    throw new i3.m("An operation is not implemented: b/138604541: Add onFill() callback for list");
                }
                if (xVar.f(autofillValueA)) {
                    throw new i3.m("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                }
            }
        }
    }

    public static final void b(d dVar, ViewStructure viewStructure) {
        if (dVar.b().a().isEmpty()) {
            return;
        }
        x xVar = x.f2895a;
        int iA = xVar.a(viewStructure, dVar.b().a().size());
        Iterator it = dVar.b().a().entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            int iIntValue = ((Number) entry.getKey()).intValue();
            e.b.a(entry.getValue());
            ViewStructure viewStructureG = xVar.g(viewStructure, iA);
            xVar.i(viewStructureG, dVar.c(), iIntValue);
            xVar.v(viewStructureG, iIntValue, dVar.d().getContext().getPackageName(), null, null);
            xVar.j(viewStructureG, j0.b(i0.f2857a.a()));
            throw null;
        }
    }
}
