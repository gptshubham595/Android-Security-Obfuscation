package j2;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e extends View {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1834d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f1835e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, Context context, ViewGroup viewGroup) {
        super(context);
        this.f1835e = gVar;
        this.f1834d = viewGroup;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        Drawable background = this.f1834d.getBackground();
        int color = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        g gVar = this.f1835e;
        if (gVar.f1842e != color) {
            gVar.f1842e = color;
            for (int size = gVar.f1839b.size() - 1; size >= 0; size--) {
                ((c) gVar.f1839b.get(size)).b(color);
            }
        }
    }
}
