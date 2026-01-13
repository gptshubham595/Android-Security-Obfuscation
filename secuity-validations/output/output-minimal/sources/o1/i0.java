package o1;

import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextPaint;
import java.text.BreakIterator;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    private final CharSequence f3913a;

    /* renamed from: b, reason: collision with root package name */
    private final TextPaint f3914b;

    /* renamed from: c, reason: collision with root package name */
    private final int f3915c;

    /* renamed from: d, reason: collision with root package name */
    private float f3916d = Float.NaN;

    /* renamed from: e, reason: collision with root package name */
    private float f3917e = Float.NaN;

    /* renamed from: f, reason: collision with root package name */
    private BoringLayout.Metrics f3918f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f3919g;

    /* renamed from: h, reason: collision with root package name */
    private CharSequence f3920h;

    public i0(CharSequence charSequence, TextPaint textPaint, int i5) {
        this.f3913a = charSequence;
        this.f3914b = textPaint;
        this.f3915c = i5;
    }

    private final float b() {
        BoringLayout.Metrics metricsE = e();
        float fCeil = metricsE != null ? metricsE.width : -1;
        if (fCeil < 0.0f) {
            fCeil = (float) Math.ceil(h(this, 0, 0, 3, null));
        }
        return j0.d(fCeil, this.f3913a, this.f3914b) ? fCeil + 0.5f : fCeil;
    }

    private final float c() {
        BreakIterator lineInstance = BreakIterator.getLineInstance(this.f3914b.getTextLocale());
        CharSequence charSequence = this.f3913a;
        int i5 = 0;
        lineInstance.setText(new c0(charSequence, 0, charSequence.length()));
        PriorityQueue priorityQueue = new PriorityQueue(10, new Comparator() { // from class: o1.h0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return i0.d((i3.n) obj, (i3.n) obj2);
            }
        });
        int next = lineInstance.next();
        while (true) {
            int i6 = i5;
            i5 = next;
            if (i5 == -1) {
                break;
            }
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new i3.n(Integer.valueOf(i6), Integer.valueOf(i5)));
            } else {
                i3.n nVar = (i3.n) priorityQueue.peek();
                if (nVar != null && ((Number) nVar.d()).intValue() - ((Number) nVar.c()).intValue() < i5 - i6) {
                    priorityQueue.poll();
                    priorityQueue.add(new i3.n(Integer.valueOf(i6), Integer.valueOf(i5)));
                }
            }
            next = lineInstance.next();
        }
        if (priorityQueue.isEmpty()) {
            return 0.0f;
        }
        Iterator it = priorityQueue.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        i3.n nVar2 = (i3.n) it.next();
        float fG = g(((Number) nVar2.a()).intValue(), ((Number) nVar2.b()).intValue());
        while (it.hasNext()) {
            i3.n nVar3 = (i3.n) it.next();
            fG = Math.max(fG, g(((Number) nVar3.a()).intValue(), ((Number) nVar3.b()).intValue()));
        }
        return fG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int d(i3.n nVar, i3.n nVar2) {
        return (((Number) nVar.d()).intValue() - ((Number) nVar.c()).intValue()) - (((Number) nVar2.d()).intValue() - ((Number) nVar2.c()).intValue());
    }

    private final CharSequence f() {
        CharSequence charSequence = this.f3920h;
        if (charSequence != null) {
            v3.n.b(charSequence);
            return charSequence;
        }
        if (!j0.f3923a) {
            return this.f3913a;
        }
        CharSequence charSequenceE = j0.e(this.f3913a);
        this.f3920h = charSequenceE;
        return charSequenceE;
    }

    private final float g(int i5, int i6) {
        return Layout.getDesiredWidth(f(), i5, i6, this.f3914b);
    }

    static /* synthetic */ float h(i0 i0Var, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i5 = 0;
        }
        if ((i7 & 2) != 0) {
            i6 = i0Var.f().length();
        }
        return i0Var.g(i5, i6);
    }

    public final BoringLayout.Metrics e() {
        if (!this.f3919g) {
            this.f3918f = e.f3854a.c(this.f3913a, this.f3914b, i1.k(this.f3915c));
            this.f3919g = true;
        }
        return this.f3918f;
    }

    public final float i() {
        if (!Float.isNaN(this.f3916d)) {
            return this.f3916d;
        }
        float fB = b();
        this.f3916d = fB;
        return fB;
    }

    public final float j() {
        if (!Float.isNaN(this.f3917e)) {
            return this.f3917e;
        }
        float fC = c();
        this.f3917e = fC;
        return fC;
    }
}
