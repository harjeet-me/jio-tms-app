import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IDynamicData } from '../dynamic-data.model';

@Component({
  selector: 'jhi-dynamic-data-detail',
  templateUrl: './dynamic-data-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class DynamicDataDetailComponent {
  dynamicData = input<IDynamicData | null>(null);

  previousState(): void {
    window.history.back();
  }
}
