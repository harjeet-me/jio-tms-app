import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IDiscrim } from '../discrim.model';

@Component({
  selector: 'jhi-discrim-detail',
  templateUrl: './discrim-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class DiscrimDetailComponent {
  discrim = input<IDiscrim | null>(null);

  previousState(): void {
    window.history.back();
  }
}
