package v1;

import android.text.Spannable;
import androidx.emoji2.text.j;
import java.util.List;
import n1.b0;
import n1.d;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class b {
    private static final void a(Spannable spannable, b0 b0Var, int i5, int i6, y1.d dVar) {
        Object[] spans = spannable.getSpans(i5, i6, j.class);
        for (Object obj : spans) {
            spannable.removeSpan((j) obj);
        }
        throw null;
    }

    public static final void b(Spannable spannable, List list, y1.d dVar) {
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            d.c cVar = (d.c) list.get(i5);
            e.b.a(cVar.a());
            a(spannable, null, cVar.b(), cVar.c(), dVar);
        }
    }
}
